package com.google.mlkit.vision.barcode.internal;

import com.google.firebase.components.ComponentRegistrar;
import defpackage.AbstractC4237fh3;
import defpackage.AbstractC9415z23;
import defpackage.C4063f33;
import defpackage.C4771hh1;
import defpackage.C5155j80;
import defpackage.C5694l83;
import defpackage.C6824pN;
import defpackage.C7057qE0;
import defpackage.C7092qN;
import defpackage.C8075u23;
import defpackage.C8128uE0;
import defpackage.I53;
import defpackage.JY;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class BarcodeRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        C6824pN c6824pNB = C7092qN.b(C5694l83.class);
        c6824pNB.a(JY.a(C4771hh1.class));
        c6824pNB.f = new C7057qE0(17);
        C7092qN c7092qNB = c6824pNB.b();
        C6824pN c6824pNB2 = C7092qN.b(I53.class);
        c6824pNB2.a(JY.a(C5694l83.class));
        c6824pNB2.a(JY.a(C5155j80.class));
        c6824pNB2.a(JY.a(C4771hh1.class));
        c6824pNB2.f = new C8128uE0();
        C7092qN c7092qNB2 = c6824pNB2.b();
        C8075u23 c8075u23 = AbstractC9415z23.P;
        Object[] objArr = {c7092qNB, c7092qNB2};
        AbstractC4237fh3.c(objArr, 2);
        return new C4063f33(objArr, 2);
    }
}
