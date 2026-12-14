package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Build;

/* JADX INFO: renamed from: ei3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3974ei3 {
    public static C6986pz0 a;

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object a(InterfaceC9247yQ interfaceC9247yQ, GM1 gm1) {
        if (!((AbstractC2902ai1) interfaceC9247yQ).O.a0) {
            Cf3.d("Cannot read CompositionLocal because the Modifier node is not currently attached.");
            throw null;
        }
        C9457zB1 c9457zB1 = (C9457zB1) S03.h(interfaceC9247yQ).i0;
        c9457zB1.getClass();
        return AbstractC4510gi3.o(c9457zB1, gm1);
    }

    public static final C6986pz0 b() {
        C6986pz0 c6986pz0 = a;
        if (c6986pz0 != null) {
            return c6986pz0;
        }
        C6450nz0 c6450nz0 = new C6450nz0("Filled.Lock", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = ZJ2.a;
        C0453Ei2 c0453Ei2 = new C0453Ei2(C8427vM.b);
        C0724Gy1 c0724Gy1 = new C0724Gy1();
        c0724Gy1.i(18.0f, 8.0f);
        c0724Gy1.f(-1.0f);
        c0724Gy1.g(17.0f, 6.0f);
        c0724Gy1.d(0.0f, -2.76f, -2.24f, -5.0f, -5.0f, -5.0f);
        c0724Gy1.j(7.0f, 3.24f, 7.0f, 6.0f);
        c0724Gy1.m(2.0f);
        c0724Gy1.g(6.0f, 8.0f);
        c0724Gy1.d(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        c0724Gy1.m(10.0f);
        c0724Gy1.d(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        c0724Gy1.f(12.0f);
        c0724Gy1.d(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        c0724Gy1.g(20.0f, 10.0f);
        c0724Gy1.d(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        c0724Gy1.b();
        c0724Gy1.i(12.0f, 17.0f);
        c0724Gy1.d(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        c0724Gy1.k(0.9f, -2.0f, 2.0f, -2.0f);
        c0724Gy1.k(2.0f, 0.9f, 2.0f, 2.0f);
        c0724Gy1.k(-0.9f, 2.0f, -2.0f, 2.0f);
        AbstractC7896tN0.k(c0724Gy1, 15.1f, 8.0f, 8.9f, 8.0f);
        c0724Gy1.g(8.9f, 6.0f);
        c0724Gy1.d(0.0f, -1.71f, 1.39f, -3.1f, 3.1f, -3.1f);
        c0724Gy1.d(1.71f, 0.0f, 3.1f, 1.39f, 3.1f, 3.1f);
        c0724Gy1.m(2.0f);
        c0724Gy1.b();
        C6450nz0.a(c6450nz0, c0724Gy1.O, "", c0453Ei2, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
        C6986pz0 c6986pz0B = c6450nz0.b();
        a = c6986pz0B;
        return c6986pz0B;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0090  */
    public static boolean c(Context context, EnumC8831wr2 enumC8831wr2) {
        boolean zD = true;
        switch (enumC8831wr2.ordinal()) {
            case 0:
                if (Build.VERSION.SDK_INT < 30) {
                    zD = AbstractC6761p73.d(context, new Intent("android.settings.ACCESSIBILITY_SETTINGS"));
                } else {
                    Intent intent = new Intent("android.settings.ACCESSIBILITY_DETAILS_SETTINGS");
                    C3775e c3775e = C3775e.a;
                    if (!AbstractC6761p73.d(context, intent.putExtra("android.intent.extra.COMPONENT_NAME", C3775e.c(context).flattenToString()))) {
                        zD = AbstractC6761p73.d(context, new Intent("android.settings.ACCESSIBILITY_SETTINGS"));
                    }
                }
                break;
            case 1:
                return AbstractC6761p73.b(context);
            case 2:
                if (!AbstractC6761p73.d(context, new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS")) && !AbstractC6761p73.a(context)) {
                    return false;
                }
                break;
            case 3:
                return AbstractC6761p73.e(context);
            case 4:
                return AbstractC6761p73.a(context);
            case 5:
                if (!AbstractC6761p73.d(context, new Intent("android.settings.VOICE_INPUT_SETTINGS")) && !AbstractC6761p73.d(context, new Intent("android.settings.MANAGE_DEFAULT_APPS_SETTINGS"))) {
                    return false;
                }
                break;
            case 6:
                if (!AbstractC6761p73.d(context, new Intent("android.settings.APP_NOTIFICATION_SETTINGS").putExtra("android.provider.extra.APP_PACKAGE", context.getPackageName())) && !AbstractC6761p73.a(context)) {
                    return false;
                }
                break;
            default:
                throw new C6288nN();
        }
        return zD;
    }
}
