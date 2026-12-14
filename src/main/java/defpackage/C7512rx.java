package defpackage;

import android.util.ArrayMap;
import java.util.HashSet;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: renamed from: rx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7512rx extends AbstractC4839hy {
    public final /* synthetic */ int a = 0;
    public Object b;
    public Object c;

    public /* synthetic */ C7512rx() {
    }

    @Override // defpackage.AbstractC4839hy
    public void a() {
        switch (this.a) {
            case 0:
                for (AbstractC4839hy abstractC4839hy : (HashSet) this.b) {
                    try {
                        ((Executor) ((ArrayMap) this.c).get(abstractC4839hy)).execute(new Z9(abstractC4839hy, 5));
                    } catch (RejectedExecutionException unused) {
                    }
                }
                break;
        }
    }

    @Override // defpackage.AbstractC4839hy
    public final void b(InterfaceC5909ly interfaceC5909ly) {
        switch (this.a) {
            case 0:
                for (AbstractC4839hy abstractC4839hy : (HashSet) this.b) {
                    try {
                        ((Executor) ((ArrayMap) this.c).get(abstractC4839hy)).execute(new M7(11, abstractC4839hy, interfaceC5909ly));
                    } catch (RejectedExecutionException unused) {
                    }
                }
                break;
            default:
                ((C3229bx) this.b).b(null);
                ((InterfaceC1449Ny) this.c).n(this);
                break;
        }
    }

    @Override // defpackage.AbstractC4839hy
    public void c(Ki3 ki3) {
        switch (this.a) {
            case 0:
                for (AbstractC4839hy abstractC4839hy : (HashSet) this.b) {
                    try {
                        ((Executor) ((ArrayMap) this.c).get(abstractC4839hy)).execute(new M7(12, abstractC4839hy, ki3));
                    } catch (RejectedExecutionException unused) {
                    }
                }
                break;
        }
    }

    public C7512rx(C3229bx c3229bx, InterfaceC1449Ny interfaceC1449Ny) {
        this.b = c3229bx;
        this.c = interfaceC1449Ny;
    }
}
