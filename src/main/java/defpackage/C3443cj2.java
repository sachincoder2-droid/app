package defpackage;

/* JADX INFO: renamed from: cj2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3443cj2 extends HH0 implements InterfaceC0971Ji0 {
    public final /* synthetic */ WU P;
    public final /* synthetic */ C6887pc0 Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ InterfaceC6123mk1 S;
    public final /* synthetic */ C2628Zg2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3443cj2(C3639dU c3639dU, C6887pc0 c6887pc0, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, C2628Zg2 c2628Zg2) {
        super(7);
        this.P = c3639dU;
        this.Q = c6887pc0;
        this.R = interfaceC6123mk1;
        this.S = interfaceC6123mk2;
        this.T = c2628Zg2;
    }

    @Override // defpackage.InterfaceC0971Ji0
    public final Object d(String str, String str2, Integer num, Boolean bool, Boolean bool2, Object obj, Object obj2) {
        int iIntValue = num.intValue();
        boolean zBooleanValue = bool.booleanValue();
        boolean zBooleanValue2 = bool2.booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
        boolean zBooleanValue4 = ((Boolean) obj2).booleanValue();
        C2628Zg2 c2628Zg2 = this.T;
        C6887pc0 c6887pc0 = this.Q;
        InterfaceC6123mk1 interfaceC6123mk1 = this.R;
        InterfaceC6123mk1 interfaceC6123mk2 = this.S;
        WU wu = this.P;
        AbstractC5030if3.f(wu, null, 0, new C3176bj2(c6887pc0, str, str2, iIntValue, zBooleanValue, zBooleanValue2, zBooleanValue3, zBooleanValue4, interfaceC6123mk1, interfaceC6123mk2, wu, c2628Zg2, null), 3);
        return UG2.a;
    }
}
