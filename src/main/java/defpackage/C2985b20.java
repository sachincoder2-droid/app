package defpackage;

import java.util.Map;

/* JADX INFO: renamed from: b20, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2985b20 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ long P;
    public final /* synthetic */ long Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2985b20(long j, long j2) {
        super(1);
        this.P = j;
        this.Q = j2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        return Boolean.valueOf(this.P - ((P10) ((Map.Entry) obj).getValue()).c > this.Q);
    }
}
