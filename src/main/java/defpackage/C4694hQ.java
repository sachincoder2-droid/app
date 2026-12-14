package defpackage;

import android.os.CancellationSignal;

/* JADX INFO: renamed from: hQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4694hQ implements CancellationSignal.OnCancelListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C4694hQ(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.os.CancellationSignal.OnCancelListener
    public final void onCancel() {
        switch (this.a) {
            case 0:
                ((SD0) this.b).g(null);
                break;
            default:
                C4901iA2 c4901iA2 = (C4901iA2) this.b;
                if (c4901iA2 != null) {
                    C3875eM0 c3875eM0 = c4901iA2.d;
                    if (c3875eM0 != null) {
                        c3875eM0.f(SA2.b);
                    }
                    C3875eM0 c3875eM1 = c4901iA2.d;
                    if (c3875eM1 != null) {
                        c3875eM1.g(SA2.b);
                        break;
                    }
                }
                break;
        }
    }
}
