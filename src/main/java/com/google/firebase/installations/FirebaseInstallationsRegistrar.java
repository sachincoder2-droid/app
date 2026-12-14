package com.google.firebase.installations;

import com.google.firebase.components.ComponentRegistrar;
import defpackage.AbstractC7718sh3;
import defpackage.BN;
import defpackage.C1678Qd0;
import defpackage.C2094Ud0;
import defpackage.C3345cN1;
import defpackage.C5407k5;
import defpackage.C6824pN;
import defpackage.C7092qN;
import defpackage.C8289uq0;
import defpackage.ExecutorC3537d52;
import defpackage.InterfaceC1313Mq;
import defpackage.InterfaceC2198Vd0;
import defpackage.InterfaceC6941po;
import defpackage.InterfaceC8557vq0;
import defpackage.JY;
import defpackage.O2;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes2.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* JADX INFO: Access modifiers changed from: private */
    public static InterfaceC2198Vd0 lambda$getComponents$0(BN bn) {
        return new C2094Ud0((C1678Qd0) bn.b(C1678Qd0.class), bn.f(InterfaceC8557vq0.class), (ExecutorService) bn.h(new C3345cN1(InterfaceC6941po.class, ExecutorService.class)), new ExecutorC3537d52((Executor) bn.h(new C3345cN1(InterfaceC1313Mq.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C7092qN> getComponents() {
        C6824pN c6824pNB = C7092qN.b(InterfaceC2198Vd0.class);
        c6824pNB.a = LIBRARY_NAME;
        c6824pNB.a(JY.a(C1678Qd0.class));
        c6824pNB.a(new JY(0, 1, InterfaceC8557vq0.class));
        c6824pNB.a(new JY(new C3345cN1(InterfaceC6941po.class, ExecutorService.class), 1, 0));
        c6824pNB.a(new JY(new C3345cN1(InterfaceC1313Mq.class, Executor.class), 1, 0));
        c6824pNB.f = new C5407k5(19);
        C7092qN c7092qNB = c6824pNB.b();
        C8289uq0 c8289uq0 = new C8289uq0();
        C6824pN c6824pNB2 = C7092qN.b(C8289uq0.class);
        c6824pNB2.e = 1;
        c6824pNB2.f = new O2(c8289uq0, 10);
        return Arrays.asList(c7092qNB, c6824pNB2.b(), AbstractC7718sh3.j(LIBRARY_NAME, "17.2.0"));
    }
}
