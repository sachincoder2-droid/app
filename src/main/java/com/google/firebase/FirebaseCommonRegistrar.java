package com.google.firebase;

import android.content.Context;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.AbstractC7718sh3;
import defpackage.C1678Qd0;
import defpackage.C2125Ul;
import defpackage.C3345cN1;
import defpackage.C3588dH0;
import defpackage.C5407k5;
import defpackage.C6824pN;
import defpackage.C6864pX;
import defpackage.C7092qN;
import defpackage.C7399rX;
import defpackage.C8289uq0;
import defpackage.InterfaceC6941po;
import defpackage.InterfaceC8557vq0;
import defpackage.InterfaceC8825wq0;
import defpackage.JY;
import defpackage.NX;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public class FirebaseCommonRegistrar implements ComponentRegistrar {
    public static String a(String str) {
        return str.replace(' ', '_').replace('/', '_');
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        String str;
        ArrayList arrayList = new ArrayList();
        C6824pN c6824pNB = C7092qN.b(NX.class);
        c6824pNB.a(new JY(2, 0, C2125Ul.class));
        c6824pNB.f = new C5407k5(7);
        arrayList.add(c6824pNB.b());
        C3345cN1 c3345cN1 = new C3345cN1(InterfaceC6941po.class, Executor.class);
        C6824pN c6824pN = new C6824pN(C7399rX.class, new Class[]{InterfaceC8557vq0.class, InterfaceC8825wq0.class});
        c6824pN.a(JY.a(Context.class));
        c6824pN.a(JY.a(C1678Qd0.class));
        c6824pN.a(new JY(2, 0, C8289uq0.class));
        c6824pN.a(new JY(1, 1, NX.class));
        c6824pN.a(new JY(c3345cN1, 1, 0));
        c6824pN.f = new C6864pX(c3345cN1, 0);
        arrayList.add(c6824pN.b());
        arrayList.add(AbstractC7718sh3.j("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(AbstractC7718sh3.j("fire-core", "21.0.0"));
        arrayList.add(AbstractC7718sh3.j("device-name", a(Build.PRODUCT)));
        arrayList.add(AbstractC7718sh3.j("device-model", a(Build.DEVICE)));
        arrayList.add(AbstractC7718sh3.j("device-brand", a(Build.BRAND)));
        arrayList.add(AbstractC7718sh3.k("android-target-sdk", new C5407k5(15)));
        arrayList.add(AbstractC7718sh3.k("android-min-sdk", new C5407k5(16)));
        arrayList.add(AbstractC7718sh3.k("android-platform", new C5407k5(17)));
        arrayList.add(AbstractC7718sh3.k("android-installer", new C5407k5(18)));
        try {
            C3588dH0.P.getClass();
            str = "1.9.24";
        } catch (NoClassDefFoundError unused) {
            str = null;
        }
        if (str != null) {
            arrayList.add(AbstractC7718sh3.j("kotlin", str));
        }
        return arrayList;
    }
}
