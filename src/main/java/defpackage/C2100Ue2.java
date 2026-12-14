package defpackage;

import java.util.List;

/* JADX INFO: renamed from: Ue2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2100Ue2 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ long P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ C8054ty1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2100Ue2(long j, long j2, InterfaceC6123mk1 interfaceC6123mk1, C8054ty1 c8054ty1) {
        super(2);
        this.P = j;
        this.Q = j2;
        this.R = interfaceC6123mk1;
        this.S = c8054ty1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        float fFloatValue = ((Number) obj).floatValue();
        ((Number) obj2).floatValue();
        long j = this.P;
        float fE = C1935Sp1.e(j);
        long j2 = this.Q;
        C1935Sp1 c1935Sp1 = new C1935Sp1(R73.a(((C1935Sp1.e(j2) - C1935Sp1.e(j)) * fFloatValue) + fE, ((C1935Sp1.f(j2) - C1935Sp1.f(j)) * fFloatValue) + C1935Sp1.f(j)));
        List list = AbstractC3156bf2.a;
        this.R.setValue(c1935Sp1);
        this.S.i((float) Math.sin(fFloatValue * 3.1415927f));
        return UG2.a;
    }
}
