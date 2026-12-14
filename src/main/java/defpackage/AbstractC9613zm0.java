package defpackage;

import android.content.Context;
import android.os.Build;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: renamed from: zm0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9613zm0 {
    public final Context a;
    public final String b;
    public final NY c;
    public final InterfaceC2405Xd d;
    public final C9307ye e;
    public final int f;
    public final Ki3 g;
    public final C0467Em0 h;

    public AbstractC9613zm0(Context context, NY ny, InterfaceC2405Xd interfaceC2405Xd, C9345ym0 c9345ym0) {
        Je3.i(context, "Null context is not permitted.");
        Je3.i(ny, "Api must not be null.");
        Je3.i(c9345ym0, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        Je3.i(applicationContext, "The provided context did not have an application context.");
        this.a = applicationContext;
        String attributionTag = Build.VERSION.SDK_INT >= 30 ? context.getAttributionTag() : null;
        this.b = attributionTag;
        this.c = ny;
        this.d = interfaceC2405Xd;
        this.e = new C9307ye(ny, interfaceC2405Xd, attributionTag);
        C0467Em0 c0467Em0F = C0467Em0.f(applicationContext);
        this.h = c0467Em0F;
        this.f = c0467Em0F.h.getAndIncrement();
        this.g = c9345ym0.a;
        HandlerC5267jZ2 handlerC5267jZ2 = c0467Em0F.m;
        handlerC5267jZ2.sendMessage(handlerC5267jZ2.obtainMessage(7, this));
    }

    public final C6956pr2 a() {
        C6956pr2 c6956pr2 = new C6956pr2(5);
        c6956pr2.P = null;
        Set setEmptySet = Collections.emptySet();
        if (((C0346Di) c6956pr2.Q) == null) {
            c6956pr2.Q = new C0346Di();
        }
        ((C0346Di) c6956pr2.Q).addAll(setEmptySet);
        Context context = this.a;
        c6956pr2.S = context.getClass().getName();
        c6956pr2.R = context.getPackageName();
        return c6956pr2;
    }

    public final C8795wi3 b(int i, C6137mo c6137mo) {
        C2272Vv2 c2272Vv2 = new C2272Vv2();
        C0467Em0 c0467Em0 = this.h;
        c0467Em0.getClass();
        c0467Em0.e(c2272Vv2, c6137mo.Q, this);
        MY2 my2 = new MY2(new ZY2(i, c6137mo, c2272Vv2, this.g), c0467Em0.i.get(), this);
        HandlerC5267jZ2 handlerC5267jZ2 = c0467Em0.m;
        handlerC5267jZ2.sendMessage(handlerC5267jZ2.obtainMessage(4, my2));
        return c2272Vv2.a;
    }
}
