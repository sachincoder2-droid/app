package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF0' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: zc0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC9566zc0 {
    public static final EnumC9566zc0 P;
    public static final EnumC9566zc0 Q;
    public static final EnumC9566zc0[] R;
    public static final /* synthetic */ EnumC9566zc0[] S;
    public final int O;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC9566zc0 EF0;

    static {
        OD0 od0 = OD0.DOUBLE;
        EnumC9566zc0 enumC9566zc0 = new EnumC9566zc0("DOUBLE", 0, 0, 1, od0);
        OD0 od1 = OD0.FLOAT;
        EnumC9566zc0 enumC9566zc1 = new EnumC9566zc0("FLOAT", 1, 1, 1, od1);
        OD0 od2 = OD0.LONG;
        EnumC9566zc0 enumC9566zc2 = new EnumC9566zc0("INT64", 2, 2, 1, od2);
        EnumC9566zc0 enumC9566zc3 = new EnumC9566zc0("UINT64", 3, 3, 1, od2);
        OD0 od3 = OD0.INT;
        EnumC9566zc0 enumC9566zc4 = new EnumC9566zc0("INT32", 4, 4, 1, od3);
        EnumC9566zc0 enumC9566zc5 = new EnumC9566zc0("FIXED64", 5, 5, 1, od2);
        EnumC9566zc0 enumC9566zc6 = new EnumC9566zc0("FIXED32", 6, 6, 1, od3);
        OD0 od4 = OD0.BOOLEAN;
        EnumC9566zc0 enumC9566zc7 = new EnumC9566zc0("BOOL", 7, 7, 1, od4);
        OD0 od5 = OD0.STRING;
        EnumC9566zc0 enumC9566zc8 = new EnumC9566zc0("STRING", 8, 8, 1, od5);
        OD0 od6 = OD0.MESSAGE;
        EnumC9566zc0 enumC9566zc9 = new EnumC9566zc0("MESSAGE", 9, 9, 1, od6);
        OD0 od7 = OD0.BYTE_STRING;
        EnumC9566zc0 enumC9566zc10 = new EnumC9566zc0("BYTES", 10, 10, 1, od7);
        EnumC9566zc0 enumC9566zc11 = new EnumC9566zc0("UINT32", 11, 11, 1, od3);
        OD0 od8 = OD0.ENUM;
        EnumC9566zc0 enumC9566zc12 = new EnumC9566zc0("ENUM", 12, 12, 1, od8);
        EnumC9566zc0 enumC9566zc13 = new EnumC9566zc0("SFIXED32", 13, 13, 1, od3);
        EnumC9566zc0 enumC9566zc14 = new EnumC9566zc0("SFIXED64", 14, 14, 1, od2);
        EnumC9566zc0 enumC9566zc15 = new EnumC9566zc0("SINT32", 15, 15, 1, od3);
        EnumC9566zc0 enumC9566zc16 = new EnumC9566zc0("SINT64", 16, 16, 1, od2);
        EnumC9566zc0 enumC9566zc17 = new EnumC9566zc0("GROUP", 17, 17, 1, od6);
        EnumC9566zc0 enumC9566zc18 = new EnumC9566zc0("DOUBLE_LIST", 18, 18, 2, od0);
        EnumC9566zc0 enumC9566zc19 = new EnumC9566zc0("FLOAT_LIST", 19, 19, 2, od1);
        EnumC9566zc0 enumC9566zc20 = new EnumC9566zc0("INT64_LIST", 20, 20, 2, od2);
        EnumC9566zc0 enumC9566zc21 = new EnumC9566zc0("UINT64_LIST", 21, 21, 2, od2);
        EnumC9566zc0 enumC9566zc22 = new EnumC9566zc0("INT32_LIST", 22, 22, 2, od3);
        EnumC9566zc0 enumC9566zc23 = new EnumC9566zc0("FIXED64_LIST", 23, 23, 2, od2);
        EnumC9566zc0 enumC9566zc24 = new EnumC9566zc0("FIXED32_LIST", 24, 24, 2, od3);
        EnumC9566zc0 enumC9566zc25 = new EnumC9566zc0("BOOL_LIST", 25, 25, 2, od4);
        EnumC9566zc0 enumC9566zc26 = new EnumC9566zc0("STRING_LIST", 26, 26, 2, od5);
        EnumC9566zc0 enumC9566zc27 = new EnumC9566zc0("MESSAGE_LIST", 27, 27, 2, od6);
        EnumC9566zc0 enumC9566zc28 = new EnumC9566zc0("BYTES_LIST", 28, 28, 2, od7);
        EnumC9566zc0 enumC9566zc29 = new EnumC9566zc0("UINT32_LIST", 29, 29, 2, od3);
        EnumC9566zc0 enumC9566zc30 = new EnumC9566zc0("ENUM_LIST", 30, 30, 2, od8);
        EnumC9566zc0 enumC9566zc31 = new EnumC9566zc0("SFIXED32_LIST", 31, 31, 2, od3);
        EnumC9566zc0 enumC9566zc32 = new EnumC9566zc0("SFIXED64_LIST", 32, 32, 2, od2);
        EnumC9566zc0 enumC9566zc33 = new EnumC9566zc0("SINT32_LIST", 33, 33, 2, od3);
        EnumC9566zc0 enumC9566zc34 = new EnumC9566zc0("SINT64_LIST", 34, 34, 2, od2);
        EnumC9566zc0 enumC9566zc35 = new EnumC9566zc0("DOUBLE_LIST_PACKED", 35, 35, 3, od0);
        P = enumC9566zc35;
        EnumC9566zc0 enumC9566zc36 = new EnumC9566zc0("FLOAT_LIST_PACKED", 36, 36, 3, od1);
        EnumC9566zc0 enumC9566zc37 = new EnumC9566zc0("INT64_LIST_PACKED", 37, 37, 3, od2);
        EnumC9566zc0 enumC9566zc38 = new EnumC9566zc0("UINT64_LIST_PACKED", 38, 38, 3, od2);
        EnumC9566zc0 enumC9566zc39 = new EnumC9566zc0("INT32_LIST_PACKED", 39, 39, 3, od3);
        EnumC9566zc0 enumC9566zc40 = new EnumC9566zc0("FIXED64_LIST_PACKED", 40, 40, 3, od2);
        EnumC9566zc0 enumC9566zc41 = new EnumC9566zc0("FIXED32_LIST_PACKED", 41, 41, 3, od3);
        EnumC9566zc0 enumC9566zc42 = new EnumC9566zc0("BOOL_LIST_PACKED", 42, 42, 3, od4);
        EnumC9566zc0 enumC9566zc43 = new EnumC9566zc0("UINT32_LIST_PACKED", 43, 43, 3, od3);
        EnumC9566zc0 enumC9566zc44 = new EnumC9566zc0("ENUM_LIST_PACKED", 44, 44, 3, od8);
        EnumC9566zc0 enumC9566zc45 = new EnumC9566zc0("SFIXED32_LIST_PACKED", 45, 45, 3, od3);
        EnumC9566zc0 enumC9566zc46 = new EnumC9566zc0("SFIXED64_LIST_PACKED", 46, 46, 3, od2);
        EnumC9566zc0 enumC9566zc47 = new EnumC9566zc0("SINT32_LIST_PACKED", 47, 47, 3, od3);
        EnumC9566zc0 enumC9566zc48 = new EnumC9566zc0("SINT64_LIST_PACKED", 48, 48, 3, od2);
        Q = enumC9566zc48;
        S = new EnumC9566zc0[]{enumC9566zc0, enumC9566zc1, enumC9566zc2, enumC9566zc3, enumC9566zc4, enumC9566zc5, enumC9566zc6, enumC9566zc7, enumC9566zc8, enumC9566zc9, enumC9566zc10, enumC9566zc11, enumC9566zc12, enumC9566zc13, enumC9566zc14, enumC9566zc15, enumC9566zc16, enumC9566zc17, enumC9566zc18, enumC9566zc19, enumC9566zc20, enumC9566zc21, enumC9566zc22, enumC9566zc23, enumC9566zc24, enumC9566zc25, enumC9566zc26, enumC9566zc27, enumC9566zc28, enumC9566zc29, enumC9566zc30, enumC9566zc31, enumC9566zc32, enumC9566zc33, enumC9566zc34, enumC9566zc35, enumC9566zc36, enumC9566zc37, enumC9566zc38, enumC9566zc39, enumC9566zc40, enumC9566zc41, enumC9566zc42, enumC9566zc43, enumC9566zc44, enumC9566zc45, enumC9566zc46, enumC9566zc47, enumC9566zc48, new EnumC9566zc0("GROUP_LIST", 49, 49, 2, od6), new EnumC9566zc0("MAP", 50, 50, 4, OD0.VOID)};
        EnumC9566zc0[] enumC9566zc0ArrValues = values();
        R = new EnumC9566zc0[enumC9566zc0ArrValues.length];
        for (EnumC9566zc0 enumC9566zc49 : enumC9566zc0ArrValues) {
            R[enumC9566zc49.O] = enumC9566zc49;
        }
    }

    public EnumC9566zc0(String str, int i, int i2, int i3, OD0 od0) {
        super(str, i);
        this.O = i2;
        int iC = AbstractC0094Ax.C(i3);
        if (iC == 1 || iC == 3) {
            od0.getClass();
        }
        if (i3 == 1) {
            od0.ordinal();
        }
    }

    public static EnumC9566zc0 valueOf(String str) {
        return (EnumC9566zc0) Enum.valueOf(EnumC9566zc0.class, str);
    }

    public static EnumC9566zc0[] values() {
        return (EnumC9566zc0[]) S.clone();
    }

    public final int a() {
        return this.O;
    }
}
