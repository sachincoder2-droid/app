package defpackage;

import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: Aj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0038Aj implements InterfaceC0064Ap1 {
    public final /* synthetic */ C7288r60 a;
    public final /* synthetic */ C0142Bj b;

    public C0038Aj(C0142Bj c0142Bj, C7288r60 c7288r60) {
        this.b = c0142Bj;
        this.a = c7288r60;
    }

    @Override // defpackage.InterfaceC0064Ap1
    public final void a(Throwable th) {
        C0142Bj c0142Bj = this.b;
        if (c0142Bj.l == this.a) {
            Executor executor = c0142Bj.j;
            C7131qW2 c7131qW2 = c0142Bj.k;
            if (executor == null || c7131qW2 == null) {
                return;
            }
            executor.execute(new M7(4, c7131qW2, th));
        }
    }

    @Override // defpackage.InterfaceC0064Ap1
    public final void b(Object obj) {
        EnumC1118Kt enumC1118Kt = (EnumC1118Kt) obj;
        Objects.requireNonNull(enumC1118Kt);
        C0142Bj c0142Bj = this.b;
        if (c0142Bj.l == this.a) {
            Objects.toString(c0142Bj.h);
            enumC1118Kt.toString();
            if (c0142Bj.h != enumC1118Kt) {
                c0142Bj.h = enumC1118Kt;
                c0142Bj.d();
            }
        }
    }
}
