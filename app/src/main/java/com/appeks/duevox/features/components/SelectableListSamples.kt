package com.appeks.duevox.features.components

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.appeks.duevox.R

/** TODO: temporary sample data of the selectable list showcase. */
internal class SelectableListSample(
    @DrawableRes val flag: Int,
    @StringRes val title: Int,
    @StringRes val subtitle: Int,
)

internal val languageSamples = listOf(
    SelectableListSample(R.drawable.img_flag_us, R.string.list_sample_english, R.string.list_sample_english_name),
    SelectableListSample(R.drawable.img_flag_ch, R.string.list_sample_spanish, R.string.list_sample_spanish_name),
    SelectableListSample(R.drawable.img_flag_ca, R.string.list_sample_french, R.string.list_sample_french_name),
    SelectableListSample(R.drawable.img_flag_au, R.string.list_sample_german, R.string.list_sample_german_name),
)

internal val currencySamples = listOf(
    SelectableListSample(R.drawable.img_flag_eu, R.string.list_sample_eur, R.string.list_sample_eur_name),
    SelectableListSample(R.drawable.img_flag_us, R.string.list_sample_usd, R.string.list_sample_usd_name),
    SelectableListSample(R.drawable.img_flag_gb, R.string.list_sample_gbp, R.string.list_sample_gbp_name),
    SelectableListSample(R.drawable.img_flag_ch, R.string.list_sample_chf, R.string.list_sample_chf_name),
    SelectableListSample(R.drawable.img_flag_ca, R.string.list_sample_cad, R.string.list_sample_cad_name),
    SelectableListSample(R.drawable.img_flag_au, R.string.list_sample_aud, R.string.list_sample_aud_name),
    SelectableListSample(R.drawable.img_flag_mx, R.string.list_sample_mxn, R.string.list_sample_mxn_name),
    SelectableListSample(R.drawable.img_flag_co, R.string.list_sample_cop, R.string.list_sample_cop_name),
    SelectableListSample(R.drawable.img_flag_ar, R.string.list_sample_ars, R.string.list_sample_ars_name),
    SelectableListSample(R.drawable.img_flag_cl, R.string.list_sample_clp, R.string.list_sample_clp_name),
)
