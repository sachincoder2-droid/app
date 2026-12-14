package defpackage;

import android.content.Context;
import android.os.Bundle;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: p63, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6756p63 {
    public static final GD0 a = new GD0(11);
    public static final C7057qE0 b = new C7057qE0(11);
    public static final C6718oz0 c = new C6718oz0();

    public static C9334yj1 a(String str, String str2, AbstractC5952m63 abstractC5952m63) {
        StringBuilder sb = new StringBuilder();
        sb.append("form-data; name=");
        C0432Ed1 c0432Ed1 = C9602zj1.e;
        AbstractC6136mn2.b(sb, str);
        if (str2 != null) {
            sb.append("; filename=");
            AbstractC6136mn2.b(sb, str2);
        }
        String string = sb.toString();
        ArrayList arrayList = new ArrayList(20);
        for (int i = 0; i < 19; i++) {
            char cCharAt = "Content-Disposition".charAt(i);
            if ('!' > cCharAt || cCharAt >= 127) {
                throw new IllegalArgumentException(AbstractC5471kJ2.i("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i), "Content-Disposition").toString());
            }
        }
        arrayList.add("Content-Disposition");
        arrayList.add(AbstractC5868ln2.s0(string).toString());
        C2558Yp0 c2558Yp0 = new C2558Yp0((String[]) arrayList.toArray(new String[0]));
        if (c2558Yp0.d("Content-Type") != null) {
            throw new IllegalArgumentException("Unexpected header: Content-Type".toString());
        }
        if (c2558Yp0.d("Content-Length") == null) {
            return new C9334yj1(c2558Yp0, abstractC5952m63);
        }
        throw new IllegalArgumentException("Unexpected header: Content-Length".toString());
    }

    public static final RX1 b(C1184Lj1 c1184Lj1) {
        GD0 gd0 = a;
        LinkedHashMap linkedHashMap = (LinkedHashMap) c1184Lj1.O;
        YX1 yx1 = (YX1) linkedHashMap.get(gd0);
        if (yx1 == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        InterfaceC4413gM2 interfaceC4413gM2 = (InterfaceC4413gM2) linkedHashMap.get(b);
        if (interfaceC4413gM2 == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle = (Bundle) linkedHashMap.get(c);
        String str = (String) linkedHashMap.get(C8770wd3.k0);
        if (str == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
        }
        XX1 xx1C = yx1.b().c();
        UX1 ux1 = xx1C instanceof UX1 ? (UX1) xx1C : null;
        if (ux1 == null) {
            throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
        }
        LinkedHashMap linkedHashMap2 = d(interfaceC4413gM2).b;
        RX1 rx1 = (RX1) linkedHashMap2.get(str);
        if (rx1 != null) {
            return rx1;
        }
        Class[] clsArr = RX1.f;
        ux1.b();
        Bundle bundle2 = ux1.c;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle(str) : null;
        Bundle bundle4 = ux1.c;
        if (bundle4 != null) {
            bundle4.remove(str);
        }
        Bundle bundle5 = ux1.c;
        if (bundle5 != null && bundle5.isEmpty()) {
            ux1.c = null;
        }
        RX1 rx1B = AbstractC4505gh3.b(bundle3, bundle);
        linkedHashMap2.put(str, rx1B);
        return rx1B;
    }

    public static final void c(YX1 yx1) {
        EnumC3344cN0 enumC3344cN0 = yx1.f().d;
        if (enumC3344cN0 != EnumC3344cN0.P && enumC3344cN0 != EnumC3344cN0.Q) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (yx1.b().c() == null) {
            UX1 ux1 = new UX1(yx1.b(), (InterfaceC4413gM2) yx1);
            yx1.b().e("androidx.lifecycle.internal.SavedStateHandlesProvider", ux1);
            yx1.f().a(new C6030mP1(ux1, 3));
        }
    }

    public static final VX1 d(InterfaceC4413gM2 interfaceC4413gM2) {
        return (VX1) new C2231Vl1(interfaceC4413gM2.e(), new TX1(), interfaceC4413gM2 instanceof InterfaceC2350Wp0 ? ((InterfaceC2350Wp0) interfaceC4413gM2).d() : C7391rV.P, 16).n(DQ1.a(VX1.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }

    public static final String e(int i, C7639sQ c7639sQ) {
        c7639sQ.l(AndroidCompositionLocals_androidKt.a);
        return ((Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b)).getResources().getString(i);
    }
}
