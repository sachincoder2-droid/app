package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class G3 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ WU Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ S72 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ G3(int i, C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, S72 s72) {
        super(1);
        this.P = i;
        this.Q = c3639dU;
        this.R = interfaceC6123mk1;
        this.S = s72;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                int iIntValue = ((Number) obj).intValue();
                this.R.setValue(Integer.valueOf(iIntValue));
                AbstractC5030if3.f(this.Q, null, 0, new F3(this.S, iIntValue, null), 3);
                break;
            case 1:
                String str = (String) obj;
                this.R.setValue(str);
                AbstractC5030if3.f(this.Q, null, 0, new K3(this.S, str, null), 3);
                break;
            case 2:
                int iIntValue2 = ((Number) obj).intValue();
                this.R.setValue(Integer.valueOf(iIntValue2));
                AbstractC5030if3.f(this.Q, null, 0, new N3(this.S, iIntValue2, null), 3);
                break;
            case 3:
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue = bool.booleanValue();
                this.R.setValue(bool);
                AbstractC5030if3.f(this.Q, null, 0, new O3(this.S, zBooleanValue, null), 3);
                break;
            case 4:
                EnumC0400Dv1 enumC0400Dv1 = (EnumC0400Dv1) obj;
                this.R.setValue(enumC0400Dv1);
                AbstractC5030if3.f(this.Q, null, 0, new U3(this.S, enumC0400Dv1, null), 3);
                break;
            case 5:
                EnumC3218bu0 enumC3218bu0 = (EnumC3218bu0) obj;
                InterfaceC6123mk1 interfaceC6123mk1 = this.R;
                interfaceC6123mk1.setValue(C3752du0.a((C3752du0) interfaceC6123mk1.getValue(), enumC3218bu0, null, 0, false, 14));
                AbstractC5030if3.f(this.Q, null, 0, new V3(this.S, enumC3218bu0, null), 3);
                break;
            case 6:
                EnumC3218bu0 enumC3218bu1 = (EnumC3218bu0) obj;
                InterfaceC6123mk1 interfaceC6123mk2 = this.R;
                interfaceC6123mk2.setValue(C3752du0.a((C3752du0) interfaceC6123mk2.getValue(), null, enumC3218bu1, 0, false, 13));
                AbstractC5030if3.f(this.Q, null, 0, new W3(this.S, enumC3218bu1, null), 3);
                break;
            case 7:
                int iIntValue3 = ((Number) obj).intValue();
                InterfaceC6123mk1 interfaceC6123mk3 = this.R;
                if (iIntValue3 != ((C3752du0) interfaceC6123mk3.getValue()).c) {
                    interfaceC6123mk3.setValue(C3752du0.a((C3752du0) interfaceC6123mk3.getValue(), null, null, iIntValue3, false, 11));
                    AbstractC5030if3.f(this.Q, null, 0, new X3(this.S, iIntValue3, null), 3);
                }
                break;
            case 8:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                InterfaceC6123mk1 interfaceC6123mk4 = this.R;
                interfaceC6123mk4.setValue(C3752du0.a((C3752du0) interfaceC6123mk4.getValue(), null, null, 0, zBooleanValue2, 7));
                AbstractC5030if3.f(this.Q, null, 0, new Y3(this.S, zBooleanValue2, null), 3);
                break;
            case 9:
                EnumC1543Ov1 enumC1543Ov1 = (EnumC1543Ov1) obj;
                this.R.setValue(enumC1543Ov1);
                AbstractC5030if3.f(this.Q, null, 0, new Z3(this.S, enumC1543Ov1, null), 3);
                break;
            case 10:
                String str2 = (String) obj;
                this.R.setValue(str2);
                AbstractC5030if3.f(this.Q, null, 0, new C2994b4(this.S, str2, null), 3);
                break;
            case 11:
                String str3 = (String) obj;
                this.R.setValue(str3);
                AbstractC5030if3.f(this.Q, null, 0, new W4(this.S, str3, null), 3);
                break;
            case 12:
                Boolean bool2 = (Boolean) obj;
                boolean zBooleanValue3 = bool2.booleanValue();
                this.R.setValue(bool2);
                AbstractC5030if3.f(this.Q, null, 0, new C1198Ln(this.S, zBooleanValue3, null), 3);
                break;
            case TYPE_UINT32_VALUE:
                String str4 = (String) obj;
                this.R.setValue(str4);
                AbstractC5030if3.f(this.Q, null, 0, new C6229n82(this.S, str4, null), 3);
                break;
            case TYPE_ENUM_VALUE:
                String str5 = (String) obj;
                this.R.setValue(str5);
                AbstractC5030if3.f(this.Q, null, 0, new C6497o82(this.S, str5, null), 3);
                break;
            case TYPE_SFIXED32_VALUE:
                Boolean bool3 = (Boolean) obj;
                boolean zBooleanValue4 = bool3.booleanValue();
                this.R.setValue(bool3);
                AbstractC5030if3.f(this.Q, null, 0, new C6765p82(this.S, zBooleanValue4, null), 3);
                break;
            case 16:
                String str6 = (String) obj;
                this.R.setValue(str6);
                AbstractC5030if3.f(this.Q, null, 0, new C7300r82(this.S, str6, null), 3);
                break;
            case TYPE_SINT32_VALUE:
                String str7 = (String) obj;
                this.R.setValue(str7);
                AbstractC5030if3.f(this.Q, null, 0, new C82(this.S, str7, null), 3);
                break;
            case TYPE_SINT64_VALUE:
                String str8 = (String) obj;
                this.R.setValue(str8);
                AbstractC5030if3.f(this.Q, null, 0, new E82(this.S, str8, null), 3);
                break;
            default:
                String str9 = (String) obj;
                this.R.setValue(str9);
                AbstractC5030if3.f(this.Q, null, 0, new I82(this.S, str9, null), 3);
                break;
        }
        return UG2.a;
    }
}
