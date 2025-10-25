package com.example.weatherapp.domain.model.enums

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.example.weatherapp.R

enum class WeatherState(
    @StringRes val stringResource: Int, @DrawableRes val dayIconResource: Int, @DrawableRes val nightIconResource: Int
) {
    CLEAR_SKY(
        R.string.weather_clear_sky, R.drawable.img_clear_sky_day, R.drawable.img_clear_sky_night
    ),
    MAINLY_CLEAR(
        R.string.weather_mainly_clear, R.drawable.img_mainly_clear_day, R.drawable.img_mainly_clear_night
    ),
    PARTLY_CLOUDY(
        R.string.weather_partly_cloudy, R.drawable.img_partly_cloudy_light, R.drawable.img_partly_cloudy_night
    ),
    OVERCAST(
        R.string.weather_overcast, R.drawable.img_overcast, R.drawable.img_overcast
    ),
    FOG(
        R.string.weather_fog, R.drawable.img_fog_day, R.drawable.img_fog_night
    ),
    DEPOSITING_RIME_FOG(
        R.string.weather_depositing_rime_fog, R.drawable.depositing_rime_fog_day, R.drawable.depositing_rime_fog_night
    ),
    DRIZZLE_LIGHT(
        R.string.weather_drizzle_light, R.drawable.drizzle_light_day, R.drawable.drizzle_light_night
    ),
    DRIZZLE_MODERATE(
        R.string.weather_drizzle_moderate, R.drawable.drizzle_moderate_day, R.drawable.drizzle_moderate_night
    ),
    DRIZZLE_DENSE(
        R.string.weather_drizzle_dense, R.drawable.drizzle_dense_day, R.drawable.drizzle_dense_night
    ),


    FREEZING_DRIZZLE_LIGHT(
        R.string.weather_light_freezing_drizzle, R.drawable.img_freezing_drizzle_light_day, R.drawable.img_freezing_drizzle_light_day
    ),
    FREEZING_DRIZZLE_DENSE(
        R.string.weather_dense_freezing_drizzle, R.drawable.dense_freezing_drizzle_day, R.drawable.dense_freezing_drizzle_night
    ),
    SLIGHT_RAIN(
        R.string.weather_slight_rain, R.drawable.img_rain_slight_day, R.drawable.img_rain_slight_night
    ),
    MODERATE_RAIN(
        R.string.weather_moderate_rain, R.drawable.img_rain_moderate_day, R.drawable.img_rain_moderate_night
    ),
    HEAVY_RAIN(
        R.string.weather_heavy_rain, R.drawable.img_rain_intensity_day, R.drawable.img_rain_intensity_night
    ),
    LIGHT_FREEZING_RAIN(
        R.string.weather_light_freezing_rain, R.drawable.img_freezing_drizzle_light_day, R.drawable.img_freezing_drizzle_light_day
    ),
    HEAVY_INTENSITY_FREEZING_RAIN(
        R.string.weather_heavy_freezing_rain, R.drawable.img_freezing_drizzle_light_day, R.drawable.img_freezing_drizzle_light_day
    ),
    SLIGHT_SNOW_FALL(
        R.string.weather_light_snow, R.drawable.img_snow_fall_day, R.drawable.img_snow_fall_light_night
    ),
    MODERATE_SNOW_FALL(
        R.string.weather_moderate_snow, R.drawable.img_snow_fall_moderate_day, R.drawable.img_snow_fall_moderate_night
    ),
    HEAVY_SNOW_FALL(
        R.string.weather_heavy_snow, R.drawable.snow_fall_intensity, R.drawable.snow_fall_intensity
    ),
    SNOW_GRAINS(
        R.string.weather_snow_grains, R.drawable.img_snow_grains, R.drawable.img_snow_grains
    ),
    SLIGHT_RAIN_SHOWERS(
        R.string.weather_light_rain_showers, R.drawable.img_rain_shower_slight_day, R.drawable.img_rain_shower_slight_night
    ),
    MODERATE_RAIN_SHOWERS(
        R.string.weather_moderate_rain_showers, R.drawable.img_rain_shower_moderate_day, R.drawable.img_rain_shower_moderate_night
    ),
    VIOLENT_RAIN_SHOWERS(
        R.string.weather_violent_rain_showers, R.drawable.img_rain_shower_violent_day, R.drawable.img_rain_shower_violent_night
    ),
    SLIGHT_SNOW_SHOWERS(
        R.string.weather_light_snow_showers, R.drawable.img_snow_shower_slight, R.drawable.img_snow_shower_slight
    ),
    HEAVY_SNOW_SHOWERS(
        R.string.weather_heavy_snow_showers, R.drawable.img_snow_shower_heavy, R.drawable.img_snow_shower_heavy
    ),
    SLIGHT_MODERATE_THUNDERSTORM(
        R.string.weather_slight_moderate_thunderstorm, R.drawable.thunderstrom_slight_or_moderate_day, R.drawable.thunderstrom_slight_or_moderate_night
    ),

    SLIGHT_HAIL_THUNDERSTORM(
        R.string.weather_slight_hail_thunderstorm, R.drawable.thunderstrom_with_slight_hail_day, R.drawable.thunderstrom_with_slight_hail_night
    ),
    HEAVY_HAIL_THUNDERSTORM(
        R.string.weather_heavy_hail_thunderstorm, R.drawable.thunderstrom_with_heavy_hail_day, R.drawable.thunderstrom_with_heavy_hail_night
    ),
    UNKNOWN(
        R.string.weather_unknown, R.drawable.img_partly_cloudy_light, R.drawable.img_partly_cloudy_night
    );

    fun getIconResource(isDay: Boolean): Int = if (isDay) dayIconResource else nightIconResource
}