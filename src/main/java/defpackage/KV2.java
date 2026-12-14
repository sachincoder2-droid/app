package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF12' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public class KV2 {
    public static final GV2 Q;
    public static final HV2 R;
    public static final IV2 S;
    public static final /* synthetic */ KV2[] T;
    public final LV2 O;
    public final int P;

    /* JADX INFO: Fake field, exist only in values array */
    KV2 EF10;

    /* JADX INFO: Fake field, exist only in values array */
    KV2 EF11;

    /* JADX INFO: Fake field, exist only in values array */
    KV2 EF12;

    static {
        KV2 kv2 = new KV2("DOUBLE", 0, LV2.DOUBLE, 1);
        KV2 kv3 = new KV2("FLOAT", 1, LV2.FLOAT, 5);
        LV2 lv2 = LV2.LONG;
        KV2 kv4 = new KV2("INT64", 2, lv2, 0);
        KV2 kv5 = new KV2("UINT64", 3, lv2, 0);
        LV2 lv3 = LV2.INT;
        KV2 kv6 = new KV2("INT32", 4, lv3, 0);
        KV2 kv7 = new KV2("FIXED64", 5, lv2, 1);
        KV2 kv8 = new KV2("FIXED32", 6, lv3, 5);
        KV2 kv9 = new KV2("BOOL", 7, LV2.BOOLEAN, 0);
        GV2 gv2 = new GV2("STRING", 8, LV2.STRING, 2);
        Q = gv2;
        LV2 lv4 = LV2.MESSAGE;
        HV2 hv2 = new HV2("GROUP", 9, lv4, 3);
        R = hv2;
        IV2 iv2 = new IV2("MESSAGE", 10, lv4, 2);
        S = iv2;
        T = new KV2[]{kv2, kv3, kv4, kv5, kv6, kv7, kv8, kv9, gv2, hv2, iv2, new JV2("BYTES", 11, LV2.BYTE_STRING, 2), new KV2("UINT32", 12, lv3, 0), new KV2("ENUM", 13, LV2.ENUM, 0), new KV2("SFIXED32", 14, lv3, 5), new KV2("SFIXED64", 15, lv2, 1), new KV2("SINT32", 16, lv3, 0), new KV2("SINT64", 17, lv2, 0)};
    }

    public KV2(String str, int i, LV2 lv2, int i2) {
        super(str, i);
        this.O = lv2;
        this.P = i2;
    }

    public static KV2 valueOf(String str) {
        return (KV2) Enum.valueOf(KV2.class, str);
    }

    public static KV2[] values() {
        return (KV2[]) T.clone();
    }
}
