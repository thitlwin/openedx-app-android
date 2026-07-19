package org.openedx.core.ui.theme

import androidx.compose.ui.graphics.Color

/**
 * MyLanGo brand palette — keep in sync with openedx-cms `src/app/globals.css` (@theme block).
 *
 * Marketing tokens:
 *   primary #DA291C, primary-hover #b82216, secondary #0A1128,
 *   accent #FDF4F5, muted #F3F4F6, muted-foreground #6B7280
 */
private val mylangoPrimary = Color(0xFFDA291C)
private val mylangoPrimaryHover = Color(0xFFB82216)
private val mylangoSecondary = Color(0xFF0A1128)
private val mylangoAccent = Color(0xFFFDF4F5)
private val mylangoAccentWarm = Color(0xFFFDF8F7)
private val mylangoMuted = Color(0xFFF3F4F6)
private val mylangoMutedForeground = Color(0xFF6B7280)
private val mylangoForeground = Color(0xFF171717)
private val mylangoBorder = Color(0xFFE5E7EB)

val light_primary = mylangoPrimary
val light_primary_variant = mylangoAccent
val light_secondary = mylangoSecondary
val light_secondary_variant = mylangoMutedForeground
val light_background = Color.White
val light_surface = mylangoMuted
val light_error = Color(0xFFE8174F)
val light_onPrimary = Color.White
val light_onSecondary = Color.White
val light_onBackground = mylangoForeground
val light_onSurface = mylangoForeground
val light_onError = Color.White
val light_onWarning = mylangoSecondary
val light_onInfo = Color.White
val light_info_variant = mylangoSecondary
val light_text_primary = mylangoSecondary
val light_text_primary_variant = mylangoMutedForeground
val light_text_primary_light = mylangoForeground
val light_text_secondary = Color(0xFFB3B3B3)
val light_text_dark = mylangoForeground
val light_text_accent = mylangoPrimary
val light_text_warning = mylangoSecondary
val light_text_field_background = mylangoMuted
val light_text_field_background_variant = Color.White
val light_text_field_border = mylangoBorder
val light_text_field_text = mylangoSecondary
val light_text_field_hint = mylangoMutedForeground
val light_text_hyper_link = mylangoPrimary

val light_primary_button_background = mylangoPrimary
val light_primary_button_border = mylangoBorder
val light_primary_button_text = Color.White
val light_primary_button_bordered_text = mylangoPrimary

val light_secondary_button_background = mylangoPrimary
val light_secondary_button_text = Color.White
val light_secondary_button_border = mylangoBorder
val light_secondary_button_bordered_background = Color.White
val light_secondary_button_bordered_text = mylangoPrimary

val light_card_view_background = mylangoAccentWarm
val light_card_view_border = mylangoBorder
val light_divider = mylangoBorder
val light_certificate_foreground = Color(0xD94BD191)
val light_bottom_sheet_toggle = mylangoMutedForeground
val light_warning = Color(0xFFFFC94D)
val light_info = mylangoSecondary
val light_rate_stars = Color(0xFFFFC94D)
val light_inactive_button_background = mylangoBorder
val light_success_green = Color(0xFF198571)
val light_success_background = Color(0xFF0D7D4D)
val light_dates_section_bar_past_due = light_warning
val light_dates_section_bar_today = light_info
val light_dates_section_bar_this_week = light_text_primary_variant
val light_dates_section_bar_next_week = light_text_field_border
val light_dates_section_bar_upcoming = mylangoBorder
val light_auth_sso_success_background = mylangoAccent
val light_auth_google_button_background = Color.White
val light_auth_facebook_button_background = Color(0xFF0866FF)
val light_auth_microsoft_button_background = Color(0xFA000000)
val light_component_horizontal_progress_completed_and_selected = Color(0xFF30A171)
val light_component_horizontal_progress_completed = Color(0xFFBBE6D7)
val light_component_horizontal_progress_selected = Color(0xFFF0CB00)
val light_component_horizontal_progress_default = Color(0xFFD6D3D1)
val light_tab_unselected_btn_background = Color.White
val light_tab_unselected_btn_content = mylangoPrimary
val light_tab_selected_btn_content = Color.White
val light_course_home_header_shade = Color(0xFFBABABA)
val light_course_home_back_btn_background = Color.White
val light_settings_title_content = Color.White
val light_progress_bar_color = light_success_green
val light_progress_bar_background_color = mylangoBorder
val light_grade_progress_bar_color = mylangoSecondary
val light_grade_progress_bar_background = mylangoBorder
val light_assignment_card_border = mylangoBorder

val dark_primary = mylangoPrimary
val dark_primary_variant = mylangoPrimaryHover
val dark_secondary = Color(0xFF03DAC6)
val dark_secondary_variant = Color(0xFF1E293B)
val dark_background = mylangoSecondary
val dark_surface = Color(0xFF1A2340)
val dark_error = Color(0xFFFF3D71)
val dark_onPrimary = Color.White
val dark_onSecondary = Color.White
val dark_onBackground = Color.White
val dark_onSurface = Color.White
val dark_onError = Color.Black
val dark_text_primary = Color.White
val dark_text_primary_light = dark_text_primary
val dark_text_primary_variant = Color(0xFFCBD5E1)
val dark_text_secondary = Color(0xFFB3B3B3)
val dark_text_dark = Color.White
val dark_text_accent = Color(0xFFFF6B61)
val dark_text_warning = mylangoSecondary
val dark_text_field_background = dark_surface
val dark_text_field_background_variant = dark_surface
val dark_text_field_border = Color(0xFF4E5A70)
val dark_text_field_text = Color.White
val dark_text_field_hint = Color(0xFF94A3B8)
val dark_text_hyper_link = Color(0xFFFF6B61)

val dark_primary_button_background = dark_primary
val dark_primary_button_text = Color.White
val dark_primary_button_border = dark_text_field_border
val dark_primary_button_bordered_text = dark_primary

val dark_secondary_button_background = dark_primary_button_background
val dark_secondary_button_text = dark_primary_button_text
val dark_secondary_button_border = dark_primary_button_border
val dark_secondary_button_bordered_background = dark_background
val dark_secondary_button_bordered_text = dark_primary_button_bordered_text

val dark_card_view_background = dark_surface
val dark_card_view_border = dark_text_field_border
val dark_divider = dark_text_field_border
val dark_certificate_foreground = Color(0xD92EB865)
val dark_bottom_sheet_toggle = dark_text_field_border
val dark_warning = Color(0xFFFFC248)
val dark_onWarning = Color.White
val dark_info = Color(0xFF94A3B8)
val dark_info_variant = Color(0xFF5478F9)
val dark_onInfo = Color.White
val dark_rate_stars = Color(0xFFFFC94D)
val dark_inactive_button_background = Color(0xFFCCD4E0)
val dark_success_green = Color(0xFF198571)
val dark_success_background = Color.White
val dark_dates_section_bar_past_due = dark_warning
val dark_dates_section_bar_today = dark_info
val dark_dates_section_bar_this_week = dark_text_primary_variant
val dark_dates_section_bar_next_week = dark_text_field_border
val dark_dates_section_bar_upcoming = Color(0xFFCCD4E0)
val dark_auth_sso_success_background = dark_surface
val dark_auth_google_button_background = dark_background
val dark_auth_facebook_button_background = Color(0xFF0866FF)
val dark_auth_microsoft_button_background = Color(0xFA000000)
val dark_component_horizontal_progress_completed_and_selected = Color(0xFF30A171)
val dark_component_horizontal_progress_completed = Color(0xFFBBE6D7)
val dark_component_horizontal_progress_selected = Color(0xFFF0CB00)
val dark_component_horizontal_progress_default = Color(0xFFD6D3D1)
val dark_tab_unselected_btn_background = dark_surface
val dark_tab_unselected_btn_content = Color.White
val dark_tab_selected_btn_content = Color.White
val dark_course_home_header_shade = Color(0xFF999999)
val dark_course_home_back_btn_background = Color.Black
val dark_settings_title_content = Color.White
val dark_progress_bar_color = dark_success_green
val dark_progress_bar_background_color = Color(0xFF8E9BAE)
val dark_grade_progress_bar_color = Color.Transparent
val dark_grade_progress_bar_background = Color(0xFF8E9BAE)
val dark_assignment_card_border = Color(0xFF8E9BAE)
