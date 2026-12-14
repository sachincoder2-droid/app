package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF3' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: l73, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC5689l73 {
    public static final EnumC5689l73 P;
    public static final EnumC5689l73 Q;
    public static final /* synthetic */ EnumC5689l73[] R;
    public final EnumC6493o73 O;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC5689l73 EF1;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC5689l73 EF2;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC5689l73 EF3;

    static {
        EnumC5689l73 enumC5689l73 = new EnumC5689l73("DOUBLE", 0, EnumC6493o73.R);
        EnumC5689l73 enumC5689l74 = new EnumC5689l73("FLOAT", 1, EnumC6493o73.Q);
        EnumC6493o73 enumC6493o73 = EnumC6493o73.P;
        EnumC5689l73 enumC5689l75 = new EnumC5689l73("INT64", 2, enumC6493o73);
        EnumC5689l73 enumC5689l76 = new EnumC5689l73("UINT64", 3, enumC6493o73);
        EnumC6493o73 enumC6493o74 = EnumC6493o73.O;
        EnumC5689l73 enumC5689l77 = new EnumC5689l73("INT32", 4, enumC6493o74);
        EnumC5689l73 enumC5689l78 = new EnumC5689l73("FIXED64", 5, enumC6493o73);
        EnumC5689l73 enumC5689l79 = new EnumC5689l73("FIXED32", 6, enumC6493o74);
        EnumC5689l73 enumC5689l710 = new EnumC5689l73("BOOL", 7, EnumC6493o73.S);
        EnumC5689l73 enumC5689l711 = new EnumC5689l73("STRING", 8, EnumC6493o73.T);
        EnumC6493o73 enumC6493o75 = EnumC6493o73.W;
        EnumC5689l73 enumC5689l712 = new EnumC5689l73("GROUP", 9, enumC6493o75);
        P = enumC5689l712;
        EnumC5689l73 enumC5689l713 = new EnumC5689l73("MESSAGE", 10, enumC6493o75);
        EnumC5689l73 enumC5689l714 = new EnumC5689l73("BYTES", 11, EnumC6493o73.U);
        EnumC5689l73 enumC5689l715 = new EnumC5689l73("UINT32", 12, enumC6493o74);
        EnumC5689l73 enumC5689l716 = new EnumC5689l73("ENUM", 13, EnumC6493o73.V);
        Q = enumC5689l716;
        R = new EnumC5689l73[]{enumC5689l73, enumC5689l74, enumC5689l75, enumC5689l76, enumC5689l77, enumC5689l78, enumC5689l79, enumC5689l710, enumC5689l711, enumC5689l712, enumC5689l713, enumC5689l714, enumC5689l715, enumC5689l716, new EnumC5689l73("SFIXED32", 14, enumC6493o74), new EnumC5689l73("SFIXED64", 15, enumC6493o73), new EnumC5689l73("SINT32", 16, enumC6493o74), new EnumC5689l73("SINT64", 17, enumC6493o73)};
    }

    public EnumC5689l73(String str, int i, EnumC6493o73 enumC6493o73) {
        super(str, i);
        this.O = enumC6493o73;
    }

    public static EnumC5689l73[] values() {
        return (EnumC5689l73[]) R.clone();
    }
}
