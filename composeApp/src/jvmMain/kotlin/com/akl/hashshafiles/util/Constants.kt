package com.akl.hashshafiles.util

object Constants {
    const val ZERO = 0
    const val ONE = 1
    const val TWO = 2
    const val CHAR_HASH = "%02x"
    const val SHA_256 = "SHA-256"
    const val PRIVATE_KEY_SHARE = "189759fab16234d6a4a95fb64e7a9d6baa74d3998a28c3de39f62c3bb45605a4"
    const val INSTANCE_MAC_HASH = "HmacSHA256"
    const val NUMBER_ONLY_PATTERN = "^\\d+$"
    const val REGEX_STYLED_TEXT_PATTERN = "([°¬_\\-#])(.*?)\\1"
    const val SEMI_BOLD_STYLED_TEXT = "#"
    const val BOLD_STYLED_TEXT = "°"
    const val ITALIC_STYLED_TEXT = "¬"
    const val UNDER_LINE_STYLED_TEXT = "_"
    const val LINE_THROUGH_STYLED_TEXT = "-"
    const val TAG_URL_KEY = "URL"
    const val TAG_CARD_TITLE = "CardTitle"

    const val EXTRA_OPTION_KEY = "OPTION_KEY"
    const val LETTER_EXCLUDE = "w"
    const val MASK_DOT = "•"
    const val CHAR_PLUS = "+"
    const val CHAR_LESS = "-"
    const val CHAR_DOT = '.'
    const val QUOTATION_MARKS = '"'
    const val MASK_DOT_OTP = '●'
    const val ALL_STATUS = "Todos los estatus disponibles"
    const val EMPTY = ""
    const val SPACE = " "
    const val DOUBLE_SLASH = "//"
    const val NEW_LINE = "\n"
    const val DEFAULT_ZERO_MINUTES_ZERO_SECONDS = "00:00"
    const val FORMAT_MINUTE_SECOND_IN_STRING = "%02d:%02d"
    const val DATE_FORMAT_PATTERN_WITH_TEXT = "dd MMM yyyy"
    const val DATE_FORMAT_PATTERN_TWO_DAY_THREE_MONTH = "dd MMM"
    const val DATE_FORMAT_PATTERN_NUMERIC = "dd/MM/yyyy"
    const val DATE_FORMAT_MASK = "##/##/####"
    const val AMOUNT_FORMAT_MASK = "#### #### #### ####"
    const val DATE_FORMAT_MASK_TWO_DAY_TWO_MONTH = "##/##"
    const val LANGUAGE_ES = "es"
    const val ERROR_CODE = "00004"
    const val ICON_ACRONYM = "ic_"
    const val UNDERSCORE = "_"
    const val DIAGONAL = "/"
    const val TAG_URL = "URL"
    const val SYMBOLS_PASSWORD = """!"#$%&/()=?¡"""
    val SYMBOLS_PASSWORD_CHARS =
        SYMBOLS_PASSWORD.toSet()
    const val ALPHABETIC_ONLY_PATTERN = "^[a-zA-Z ]*$"

    const val PATERN_TO_MONEY = "[^0-9.-]"
    const val REGEX_CLEAN_ACCOUNT = "[-_., ]"
    const val MASK_SYMBOL = "****"
    const val AT_SYMBOL = "@"
    const val LINK_TAG_PATTERN = """<a\s+id=["']?([^"'>\s]+)["']?\s*>(.*?)</a>"""
    const val DOLLAR_SIGN = "$"
    const val MASK_PLACEHOLDER_DEFAULT = '#'
    const val MONEY_MASK = "%,.2f"
    const val DECIMAL_FORMAT_THREE_DECIMALS = "#,###"
    const val MX_COUNTRY = "MX"

    const val ANIMATION_SKELETON = 1000
    const val ANIMATION_DISAPPEARING = 300
    const val ONE_MINUTE = 60
    const val TWO_MINUTES = 2
    const val THREE = 3
    const val FOUR = 4
    const val FIVE = 5
    const val SIX = 6
    const val SEVEN = 7
    const val EIGHT = 8
    const val TEN = 10
    const val TWELVE = 12
    const val TWENTY = 20
    const val FIFTY = 50
    const val FIFTEEN = 15
    const val TWENTY_FIVE = 25
    const val TWENTY_FOUR = 24
    const val TWENTY_SEVEN = 27
    const val THIRTY = 30
    const val ONE_HUNDRED_FIFTY = 150
    const val LIST_SIZE = 50
    const val ROUNDED_CORNER_RADIUS = 50
    const val FORTY = 40
    const val SIXTY = 60
    const val TWO_HUNDRED_TWENTY = 220
    const val ONE_HUNDRED_ELEVEN = 111
    const val NINE_HUNDRED_NINETY_NINE = 999
    const val TWO_HUNDRED_FIFTY = 250
    const val MIN_PASSWORD_LENGTH = 8
    const val MAX_PASSWORD_LENGTH = 12
    const val THREE_HOUNDRED_SIXTY_FLOAT = 360f
    const val DELAY_REFRESH_MILLIS = 1500L
    const val FRACTION_0_7_FLOAT = 0.7f
    const val FRACTION_0_0_8_FLOAT = 0.08f

    const val ZERO_FLOAT = 0f
    const val ZERO_ONE_FLOAT = 0.1f
    const val ZERO_TWO_FLOAT = 0.2f
    const val ZERO_THREE_FLOAT = 0.3f
    const val ZERO_THREE_THREE_FLOAT = 0.33f
    const val ZERO_FOUR_FLOAT = 0.4f
    const val ZERO_FIVE_FLOAT = 0.5f
    const val ZERO_DOT_ZERO_FIVE_FLOAT = 0.05f
    const val ZERO_SIX_FLOAT = 0.6f
    const val ZERO_SIX_SIX_FLOAT = 0.66f
    const val ZERO_SEVEN_FLOAT = 0.7f
    const val ZERO_FIFTEEN_FLOAT = 0.15f
    const val ZERO_SIXTY_FIVE_FLOAT = 0.65f
    const val ZERO_SEVENTY_FIVE_FLOAT = 0.75f
    const val ZERO_EIGHTY_FIVE_FLOAT = 0.85f
    const val ZERO_NINETY_FLOAT = 0.90f
    const val ZERO_NINETY_FIVE_FLOAT = 0.95f
    const val ONE_FLOAT = 1f
    const val TWO_FLOAT = 2f
    const val FOUR_FLOAT = 4f
    const val FIVE_FLOAT = 5f
    const val SIX_FLOAT = 5f
    const val EIGHT_FLOAT = 8f
    const val TEN_FLOAT = 10f
    const val FORTY_FLOAT = 40f
    const val SIXTY_FLOAT = 60f
    const val EIGHTY_FLOAT = 80f
    const val NINETY_FLOAT = 90f
    const val ONE_HUNDRED_FLOAT = 100f
    const val NUMBER_THREE_FLOAT = 3f
    const val SCALE_FACTOR_120F = 1.2f
    const val SCALE_FACTOR_110F = 1.1f
    const val SCALE_FACTOR_130F = 1.3f
    const val SCALE_FACTOR_150F = 1.5f
    const val SCALE_FACTOR_175F = 1.75f
    const val ZERO_DOT_FIVE_FLOAT = 0.5f
    const val ONE_SECOND = 1000L
    const val TWO_SECONDS = 2000L
    const val THREE_SECONDS = 3000L
    const val FIVE_MILLISECOND = 5000L
    const val HTML_LINE_BREAK = "<br>"
    const val ROUNDED_CORNER_SHAPE = 50
    const val TWENTY_FOUR_THOUSAND = 24_000.0
    const val AMOUNT_FAKE_DEMO = "$232,567.90"
    const val TEN_THOUSAND_DOUBLE = "$10,000.00"
    const val TEN_THOUSAND = 10_000.0
    const val VALUE_2500 = 2_500
    const val VALUE_5000 = 5_000
    const val VALUE_6666 = 6_666
    const val VALUE_9000 = 9_000
    const val TEN_THOUSAND_INT = 10_000

    const val TWENTY_FIVE_THOUSAND_FLOAT = 25000f
    const val FIFTY_THOUSAND_FLOAT = 50000f
    const val SEVENTY_FIVE_THOUSAND_FLOAT = 75000f

    const val CIRCLE_PROGRESS_MULTIPLIER_90 = 90f
    const val CIRCLE_PROGRESS_MULTIPLIER_150 = 150f
    const val CIRCLE_PROGRESS_MULTIPLIER_360 = 360f
    const val WIDTH_RATIO_95 = 0.95f
    const val WIDTH_RATIO_35 = 0.35f
    const val WIDTH_RATIO_45 = 0.45f
    const val WIDTH_RATIO_85 = 0.85f
    const val WIDTH_RATIO_75 = 0.75f
    const val WIDTH_RATIO_65 = 0.65f
    const val MODIFIER_WEIGHT = 1f
    const val PROGRESS_FLOAT_0 = 0f
    const val PROGRESS_FLOAT_25 = 0.25f
    const val PROGRESS_FLOAT_01 = 0.1f
    const val PROGRESS_FLOAT_50 = 0.5f
    const val ALPHA_COLOR_50 = 0.5f
    const val PROGRESS_FLOAT_100 = 1f
    const val FRACTION_0_8_FLOAT = 0.8F
    const val FRACTION_0_4_FLOAT = 0.4F
    const val FRACTION_0_5_FLOAT = 0.5F

    const val TIME_ANIMATION_DEMO = 10000L

    const val APPLICATION_PDF = "application/pdf"
    const val TEMP_PDF = "tempPdf"
    const val FORMAT_PDF = ".pdf"

    const val ROUNDED_CORNER_50 = 50
    const val ROUNDED_CORNER_16 = 16
    const val ROUNDED_CORNER_12 = 12

    const val FONT_SIZE_CIRCLE_AVATAR = 2.4


    // COLORS
    const val LUMINANCE_ALPHA_RED = 0.299f
    const val LUMINANCE_ALPHA_GREEN = 0.587f
    const val LUMINANCE_ALPHA_BLUE = 0.114f
    const val FACTOR_LUMINANCE_DARKEN_RED = 0.6f
    const val FACTOR_LUMINANCE_DARKEN_GREEN = 0.2f
    const val FACTOR_LUMINANCE_DARKEN_BLUE = 0.2f
    const val FACTOR_LUMINANCE_FOR_SATURATION_LIGHTEN = 0.4f
    const val FACTOR_LUMINANCE_FOR_LIGHTEN = 0.5f

    const val POINT = "."
    const val CHECKBOX = "checkbox"
    const val RADIOBUTTON = "radio"
    const val THRESHOLD = 0.2f

    const val TEST_WIDTH = 100
    const val TEST_HEIGHT = 200

    const val YEAR_2024 = 2024
    const val TEST_YEAR = 2025
    const val YEAR_2026 = 2026
    const val TEST_PAST_YEAR = 2025

    const val TEST_PATTERN_DATE = "d 'de' MMMM 'de' yyyy"

    //CONSTANTS AMOUNTS
    const val MIN_AMOUNT = 0
    const val CURRENT_AMOUNT = 40000
    const val VALUE_3_500: Long = 3_500
    const val MID_AMOUNT = 25_000
    const val MID_MEDIUM_AMOUNT = 60_000
    const val MAX_AMOUNT = 12_0000
    const val AMOUNT_6K = 60000

    //CONSTANTS SHARE
    const val TYPE_IMAGE = "image/png"
    const val SHARE_IMAGE = "Compartir imagen"
    const val IMAGE_NAME = "shared_image_"
    const val PNG = ".png"
    const val ONE_HUNDRED = 100

    // Skeleton fractions
    const val SKELETON_TITLE_FRACTION = 0.4f
    const val SKELETON_LEFT_COLUMN_FRACTION = 0.75f
    const val SKELETON_RIGHT_COLUMN_TOP_FRACTION = 0.75f
    const val SKELETON_RIGHT_COLUMN_BOTTOM_FRACTION = 0.55f
    const val ANIMATION_MOVEMENT_SKELETON = 4000L


    // Credit Limit Slider Constants
    const val CREDIT_LIMIT_MIN_VALUE = 1000f
    const val CREDIT_LIMIT_MAX_VALUE = 10000f
    const val CREDIT_LIMIT_STEP_SIZE = 100f
    const val EXPECTED_STEPS = 89
    const val MAX_REASONABLE_CREDIT_LIMIT = 100000

    const val TEST_BIOMETRIC_DISPLAY = "TEST_BIOMETRIC_DISPLAY"

    // CardDetailRewards Constants
    const val SECOND_ITEM = 100_000
    const val THIRD_ITEM = 200_000
    const val FOURTH_ITEM = 300_000

    // Font weights
    const val FONT_WEIGHT_NORMAL = 400
    const val FONT_WEIGHT_MEDIUM = 510
    const val FONT_WEIGHT_BOLD = 700

    // Layout weights
    const val WEIGHT_FULL = 1f
    const val WEIGHT_HALF = 0.5f

    val RANGE_NUMBER = 1..100000
    val RANGE_NUMBER_SIMPLE = 1..1000

    // TAG CHECKBOX TESTING
    const val CHECKBOX_PARENT_TRISTATE_TAG = "CheckboxParent_TriState"
    const val CHECKBOX_CHILD_TAG_PREFIX = "CheckboxParent_Child_"
    const val CHECKBOX_CHILD_CHECKBOX_TAG_SUFFIX = "_Checkbox"

    // STEPPER CONSTANTS
    const val STEPPER_STATE_COMPLETE = "Complete"
    const val STEPPER_STATE_IN_PROGRESS = "InProgress"
    const val STEPPER_STATE_IN_COMPLETE = "InComplete"
}