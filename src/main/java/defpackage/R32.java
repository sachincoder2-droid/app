package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class R32 extends AbstractC3424cf3 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ C3532d42 b;

    public R32(Context context, C3532d42 c3532d42) {
        this.a = context;
        this.b = c3532d42;
    }

    @Override // defpackage.AbstractC3424cf3
    public final void g(InterfaceC1446Nx0 interfaceC1446Nx0) {
        Object nu1;
        Object value;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            nu1 = S32.g(this.a, interfaceC1446Nx0);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        C3532d42 c3532d42 = this.b;
        if (!(nu1 instanceof NU1)) {
            C5911ly1 c5911ly1 = (C5911ly1) nu1;
            Bitmap bitmap = (Bitmap) c5911ly1.O;
            String str = (String) c5911ly1.P;
            File file = AbstractC3806e6.a;
            PU1.f("SELFIE shot path=", str);
            c3532d42.g = true;
            C2544Yl2 c2544Yl2 = c3532d42.h;
            do {
                value = c2544Yl2.getValue();
            } while (!c2544Yl2.h(value, C4335g42.a((C4335g42) value, EnumC6246nC1.R, null, null, 0.0f, 0, bitmap, str, null, null, null, 926)));
            C2544Yl2 c2544Yl3 = E32.e;
            A32 a32 = new A32(1, jElapsedRealtime, str, "");
            c2544Yl3.getClass();
            c2544Yl3.j(null, a32);
        }
        C3532d42 c3532d43 = this.b;
        Throwable thA = OU1.a(nu1);
        if (thA != null) {
            File file2 = AbstractC3806e6.a;
            String simpleName = thA.getClass().getSimpleName();
            String message = thA.getMessage();
            AbstractC3806e6.c("SELFIE save failed " + simpleName + ": " + (message != null ? AbstractC5868ln2.p0(120, message) : null));
            String message2 = thA.getMessage();
            if (message2 == null) {
                message2 = thA.getClass().getSimpleName();
            }
            S32.f(c3532d43, message2, jElapsedRealtime);
        }
    }

    @Override // defpackage.AbstractC3424cf3
    public final void h(C0195Bw0 c0195Bw0) {
        File file = AbstractC3806e6.a;
        String message = c0195Bw0.getMessage();
        String strP0 = message != null ? AbstractC5868ln2.p0(120, message) : null;
        StringBuilder sb = new StringBuilder("SELFIE capture failed ");
        int i = c0195Bw0.O;
        sb.append(i);
        sb.append(": ");
        sb.append(strP0);
        AbstractC3806e6.c(sb.toString());
        String message2 = c0195Bw0.getMessage();
        if (message2 == null) {
            message2 = AbstractC6494o8.j("capture ", i);
        }
        S32.f(this.b, message2, SystemClock.elapsedRealtime());
    }
}
