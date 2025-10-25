package com.example.weatherapp.data

import android.Manifest
import android.content.Context
import android.location.Address
import android.location.Geocoder
import android.os.Build
import androidx.annotation.RequiresPermission
import com.example.weatherapp.domain.GoogleLocationService
import com.example.weatherapp.domain.model.Location
import com.google.android.gms.location.FusedLocationProviderClient
import kotlinx.coroutines.suspendCancellableCoroutine
import java.util.Locale
import kotlin.coroutines.resumeWithException

class GoogleLocationServiceImp(
    private val fusedLocationClient: FusedLocationProviderClient,
    private val context: Context,
) : GoogleLocationService {

    @RequiresPermission(allOf = [Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION])
    override suspend fun getCurrentLocation(): Location =

        suspendCancellableCoroutine { scope ->

                    fusedLocationClient.lastLocation
                        .addOnSuccessListener { location ->
                            if (location != null) {
                                val geocoder = Geocoder(context, Locale.getDefault())

                                // Use new async API (API 33+)
                                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                                    geocoder.getFromLocation(
                                        location.latitude,
                                        location.longitude,
                                        1,
                                        object : Geocoder.GeocodeListener {
                                            override fun onGeocode(addresses: MutableList<Address>) {
                                                val government =
                                                    addresses.firstOrNull()?.adminArea
                                                        ?: "Unknown State"
                                                scope.resume(
                                                    Location(
                                                        latitude = location.latitude,
                                                        longitude = location.longitude,
                                                        government = government,
                                                    )
                                                ) { cause, _, _ -> scope.cancel(cause) }
                                            }

                                            override fun onError(errorMessage: String?) {
                                                scope.resumeWithException(
                                                    Exception(errorMessage ?: "Geocoder failed")
                                                )
                                            }
                                        }
                                    )
                                } else {
                                    // Fallback for older devices (synchronous call)
                                    try {
                                        val addresses = geocoder.getFromLocation(
                                            location.latitude,
                                            location.longitude,
                                            1
                                        )
                                        val government =
                                            addresses?.firstOrNull()?.adminArea ?: "Unknown State"
                                        scope.resume(
                                            Location(
                                                latitude = location.latitude,
                                                longitude = location.longitude,
                                                government = government,
                                            )
                                        ) { cause, _, _ -> scope.cancel(cause) }
                                    } catch (e: Exception) {
                                        scope.resumeWithException(e)
                                    }
                                }
                            } else {
                                scope.resumeWithException(Exception("Location is null"))
                            }
                        }
                        .addOnFailureListener {
                            scope.resumeWithException(it)
                        }
                }
            }
