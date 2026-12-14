package com.google.mlkit.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import defpackage.C0715Gw0;
import defpackage.C1799Rh1;
import defpackage.C3323cI;
import defpackage.C3933ea2;
import defpackage.C4771hh1;
import defpackage.C5155j80;
import defpackage.C5305jh1;
import defpackage.C6536oI;
import defpackage.C6718oz0;
import defpackage.C6824pN;
import defpackage.C7092qN;
import defpackage.C7324rE0;
import defpackage.C7592sE0;
import defpackage.C9554zZ2;
import defpackage.GD0;
import defpackage.H53;
import defpackage.IZ2;
import defpackage.JY;
import defpackage.KS1;
import defpackage.LS1;
import defpackage.UF0;
import defpackage.Vg3;
import defpackage.ZZ2;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class CommonComponentRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        C7092qN c7092qN = C3933ea2.b;
        C6824pN c6824pNB = C7092qN.b(C1799Rh1.class);
        c6824pNB.a(JY.a(C4771hh1.class));
        c6824pNB.f = new C6718oz0();
        C7092qN c7092qNB = c6824pNB.b();
        C6824pN c6824pNB2 = C7092qN.b(C5305jh1.class);
        c6824pNB2.f = new GD0(17);
        C7092qN c7092qNB2 = c6824pNB2.b();
        C6824pN c6824pNB3 = C7092qN.b(LS1.class);
        c6824pNB3.a(new JY(2, 0, KS1.class));
        c6824pNB3.f = new C7324rE0();
        C7092qN c7092qNB3 = c6824pNB3.b();
        C6824pN c6824pNB4 = C7092qN.b(C5155j80.class);
        c6824pNB4.a(new JY(1, 1, C5305jh1.class));
        c6824pNB4.f = new C7592sE0();
        C7092qN c7092qNB4 = c6824pNB4.b();
        C6824pN c6824pNB5 = C7092qN.b(C3323cI.class);
        c6824pNB5.f = new C0715Gw0(18);
        C7092qN c7092qNB5 = c6824pNB5.b();
        C6824pN c6824pNB6 = C7092qN.b(C6536oI.class);
        c6824pNB6.a(JY.a(C3323cI.class));
        c6824pNB6.f = new GD0(18);
        C7092qN c7092qNB6 = c6824pNB6.b();
        C6824pN c6824pNB7 = C7092qN.b(H53.class);
        c6824pNB7.a(JY.a(C4771hh1.class));
        c6824pNB7.f = new UF0(18);
        C7092qN c7092qNB7 = c6824pNB7.b();
        C6824pN c6824pNB8 = C7092qN.b(KS1.class);
        c6824pNB8.e = 1;
        c6824pNB8.a(new JY(1, 1, H53.class));
        c6824pNB8.f = new C0715Gw0(19);
        C7092qN c7092qNB8 = c6824pNB8.b();
        C9554zZ2 c9554zZ2 = IZ2.P;
        Object[] objArr = {c7092qN, c7092qNB, c7092qNB2, c7092qNB3, c7092qNB4, c7092qNB5, c7092qNB6, c7092qNB7, c7092qNB8};
        Vg3.d(objArr, 9);
        return new ZZ2(objArr, 9);
    }
}
