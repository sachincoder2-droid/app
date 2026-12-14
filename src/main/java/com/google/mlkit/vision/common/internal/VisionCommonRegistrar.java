package com.google.mlkit.vision.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import defpackage.AbstractC6494o8;
import defpackage.AbstractC6923pj1;
import defpackage.Ah3;
import defpackage.C1799Rh1;
import defpackage.C6824pN;
import defpackage.C7092qN;
import defpackage.C7191qj1;
import defpackage.Fd3;
import defpackage.JY;
import defpackage.Oe3;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class VisionCommonRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        C6824pN c6824pNB = C7092qN.b(C7191qj1.class);
        c6824pNB.a(new JY(2, 0, AbstractC6923pj1.class));
        c6824pNB.f = C1799Rh1.e0;
        Object[] objArr = {c6824pNB.b()};
        for (int i = 0; i < 1; i++) {
            Fd3 fd3 = Oe3.P;
            if (objArr[i] == null) {
                throw new NullPointerException(AbstractC6494o8.j("at index ", i));
            }
        }
        Fd3 fd4 = Oe3.P;
        return new Ah3(objArr, 1);
    }
}
