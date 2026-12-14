package defpackage;

import android.content.Context;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: Bg0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class CallableC0131Bg0 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ C8890x5 d;
    public final /* synthetic */ int e;

    public /* synthetic */ CallableC0131Bg0(String str, Context context, C8890x5 c8890x5, int i, int i2) {
        this.a = i2;
        this.b = str;
        this.c = context;
        this.d = c8890x5;
        this.e = i;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
            case 0:
                return AbstractC0339Dg0.a(this.b, this.c, this.d, this.e);
            default:
                try {
                    return AbstractC0339Dg0.a(this.b, this.c, this.d, this.e);
                } catch (Throwable unused) {
                    return new C0235Cg0(-3);
                }
        }
    }
}
