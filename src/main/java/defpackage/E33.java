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
/* JADX INFO: loaded from: classes.dex */
public final class E33 {
    public static final E33 P;
    public static final E33 Q;
    public static final E33[] R;
    public static final /* synthetic */ E33[] S;
    public final int O;

    /* JADX INFO: Fake field, exist only in values array */
    E33 EF0;

    static {
        EnumC7281r43 enumC7281r43 = EnumC7281r43.S;
        E33 e33 = new E33("DOUBLE", 0, 0, 1, enumC7281r43);
        EnumC7281r43 enumC7281r44 = EnumC7281r43.R;
        E33 e34 = new E33("FLOAT", 1, 1, 1, enumC7281r44);
        EnumC7281r43 enumC7281r45 = EnumC7281r43.Q;
        E33 e35 = new E33("INT64", 2, 2, 1, enumC7281r45);
        E33 e36 = new E33("UINT64", 3, 3, 1, enumC7281r45);
        EnumC7281r43 enumC7281r46 = EnumC7281r43.P;
        E33 e37 = new E33("INT32", 4, 4, 1, enumC7281r46);
        E33 e38 = new E33("FIXED64", 5, 5, 1, enumC7281r45);
        E33 e39 = new E33("FIXED32", 6, 6, 1, enumC7281r46);
        EnumC7281r43 enumC7281r47 = EnumC7281r43.T;
        E33 e310 = new E33("BOOL", 7, 7, 1, enumC7281r47);
        EnumC7281r43 enumC7281r48 = EnumC7281r43.U;
        E33 e311 = new E33("STRING", 8, 8, 1, enumC7281r48);
        EnumC7281r43 enumC7281r49 = EnumC7281r43.X;
        E33 e312 = new E33("MESSAGE", 9, 9, 1, enumC7281r49);
        EnumC7281r43 enumC7281r410 = EnumC7281r43.V;
        E33 e313 = new E33("BYTES", 10, 10, 1, enumC7281r410);
        E33 e314 = new E33("UINT32", 11, 11, 1, enumC7281r46);
        EnumC7281r43 enumC7281r411 = EnumC7281r43.W;
        E33 e315 = new E33("ENUM", 12, 12, 1, enumC7281r411);
        E33 e316 = new E33("SFIXED32", 13, 13, 1, enumC7281r46);
        E33 e317 = new E33("SFIXED64", 14, 14, 1, enumC7281r45);
        E33 e318 = new E33("SINT32", 15, 15, 1, enumC7281r46);
        E33 e319 = new E33("SINT64", 16, 16, 1, enumC7281r45);
        E33 e320 = new E33("GROUP", 17, 17, 1, enumC7281r49);
        E33 e321 = new E33("DOUBLE_LIST", 18, 18, 2, enumC7281r43);
        E33 e322 = new E33("FLOAT_LIST", 19, 19, 2, enumC7281r44);
        E33 e323 = new E33("INT64_LIST", 20, 20, 2, enumC7281r45);
        E33 e324 = new E33("UINT64_LIST", 21, 21, 2, enumC7281r45);
        E33 e325 = new E33("INT32_LIST", 22, 22, 2, enumC7281r46);
        E33 e326 = new E33("FIXED64_LIST", 23, 23, 2, enumC7281r45);
        E33 e327 = new E33("FIXED32_LIST", 24, 24, 2, enumC7281r46);
        E33 e328 = new E33("BOOL_LIST", 25, 25, 2, enumC7281r47);
        E33 e329 = new E33("STRING_LIST", 26, 26, 2, enumC7281r48);
        E33 e330 = new E33("MESSAGE_LIST", 27, 27, 2, enumC7281r49);
        E33 e331 = new E33("BYTES_LIST", 28, 28, 2, enumC7281r410);
        E33 e332 = new E33("UINT32_LIST", 29, 29, 2, enumC7281r46);
        E33 e333 = new E33("ENUM_LIST", 30, 30, 2, enumC7281r411);
        E33 e334 = new E33("SFIXED32_LIST", 31, 31, 2, enumC7281r46);
        E33 e335 = new E33("SFIXED64_LIST", 32, 32, 2, enumC7281r45);
        E33 e336 = new E33("SINT32_LIST", 33, 33, 2, enumC7281r46);
        E33 e337 = new E33("SINT64_LIST", 34, 34, 2, enumC7281r45);
        E33 e338 = new E33("DOUBLE_LIST_PACKED", 35, 35, 3, enumC7281r43);
        P = e338;
        E33 e339 = new E33("FLOAT_LIST_PACKED", 36, 36, 3, enumC7281r44);
        E33 e340 = new E33("INT64_LIST_PACKED", 37, 37, 3, enumC7281r45);
        E33 e341 = new E33("UINT64_LIST_PACKED", 38, 38, 3, enumC7281r45);
        E33 e342 = new E33("INT32_LIST_PACKED", 39, 39, 3, enumC7281r46);
        E33 e343 = new E33("FIXED64_LIST_PACKED", 40, 40, 3, enumC7281r45);
        E33 e344 = new E33("FIXED32_LIST_PACKED", 41, 41, 3, enumC7281r46);
        E33 e345 = new E33("BOOL_LIST_PACKED", 42, 42, 3, enumC7281r47);
        E33 e346 = new E33("UINT32_LIST_PACKED", 43, 43, 3, enumC7281r46);
        E33 e347 = new E33("ENUM_LIST_PACKED", 44, 44, 3, enumC7281r411);
        E33 e348 = new E33("SFIXED32_LIST_PACKED", 45, 45, 3, enumC7281r46);
        E33 e349 = new E33("SFIXED64_LIST_PACKED", 46, 46, 3, enumC7281r45);
        E33 e350 = new E33("SINT32_LIST_PACKED", 47, 47, 3, enumC7281r46);
        E33 e351 = new E33("SINT64_LIST_PACKED", 48, 48, 3, enumC7281r45);
        Q = e351;
        S = new E33[]{e33, e34, e35, e36, e37, e38, e39, e310, e311, e312, e313, e314, e315, e316, e317, e318, e319, e320, e321, e322, e323, e324, e325, e326, e327, e328, e329, e330, e331, e332, e333, e334, e335, e336, e337, e338, e339, e340, e341, e342, e343, e344, e345, e346, e347, e348, e349, e350, e351, new E33("GROUP_LIST", 49, 49, 2, enumC7281r49), new E33("MAP", 50, 50, 4, EnumC7281r43.O)};
        E33[] e33ArrValues = values();
        R = new E33[e33ArrValues.length];
        for (E33 e352 : e33ArrValues) {
            R[e352.O] = e352;
        }
    }

    public E33(String str, int i, int i2, int i3, EnumC7281r43 enumC7281r43) {
        super(str, i);
        this.O = i2;
        int i4 = i3 - 1;
        if (i4 == 1 || i4 == 3) {
            enumC7281r43.getClass();
        }
        if (i3 == 1) {
            EnumC7281r43 enumC7281r44 = EnumC7281r43.O;
            enumC7281r43.ordinal();
        }
    }

    public static E33[] values() {
        return (E33[]) S.clone();
    }

    public final int a() {
        return this.O;
    }
}
