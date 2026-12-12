package com.coffin299.universalingredientbridge.config;

/**
 * Config で個別に有効・無効を切り替える互換モジュール識別子。
 */
public enum CompatModule {
    // Farmer's Delight 系
    FARMERSDELIGHT("farmersdelight"),
    // Croptopia
    CROPTOPIA("croptopia"),
    // Create およびキッチン連携
    CREATE("create"),
    // Brewin' And Chewin'
    BREWINANDCHEWIN("brewinandchewin"),
    // Bakeries
    BAKERIES("bakeries"),
    // Let's Do (Farm & Charm / Bakery / HerbalBrews)
    LETSDO("letsdo"),
    // Kaleidoscope 料理・酒
    KALEIDOSCOPE("kaleidoscope"),
    // ExtraDelight
    EXTRADELIGHT("extradelight"),
    // Cultural Delights / Cooks Collection / Hearth & Harvest などその他
    OTHER("other");

    // Config キーおよび条件 JSON で使う識別子
    private final String id;

    CompatModule(String id) {
        // 識別子を保持する
        this.id = id;
    }

    /**
     * Config / 条件 JSON 用のモジュール ID を返す。
     */
    public String id() {
        // 保持している ID を返す
        return id;
    }

    /**
     * 文字列からモジュールを解決する。不明なら null。
     */
    public static CompatModule fromId(String raw) {
        // null は未指定として扱う
        if (raw == null) {
            return null;
        }
        // 大小無視で照合する
        String needle = raw.trim().toLowerCase();
        // 全列挙を走査する
        for (CompatModule module : values()) {
            // ID が一致したら返す
            if (module.id.equals(needle)) {
                return module;
            }
        }
        // 見つからなければ null
        return null;
    }
}
