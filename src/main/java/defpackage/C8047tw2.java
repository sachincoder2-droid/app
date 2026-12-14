package defpackage;

import java.util.List;

/* JADX INFO: renamed from: tw2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8047tw2 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ String P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ C8322uy1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8047tw2(String str, long j, int i, C8322uy1 c8322uy1) {
        super(1);
        this.P = str;
        this.Q = j;
        this.R = i;
        this.S = c8322uy1;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        long jLongValue = ((Number) obj).longValue();
        List list = VO0.a;
        this.S.i(VO0.a(this.P.length(), (jLongValue - this.Q) * ((long) this.R)));
        return UG2.a;
    }
}
