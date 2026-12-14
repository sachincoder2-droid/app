package com.google.firebase.messaging;

import com.google.firebase.components.ComponentRegistrar;
import defpackage.AbstractC7718sh3;
import defpackage.AbstractC9355yo2;
import defpackage.BN;
import defpackage.C1678Qd0;
import defpackage.C3345cN1;
import defpackage.C6824pN;
import defpackage.C6864pX;
import defpackage.C7092qN;
import defpackage.InterfaceC2198Vd0;
import defpackage.InterfaceC2406Xd0;
import defpackage.InterfaceC6408no2;
import defpackage.InterfaceC8825wq0;
import defpackage.JY;
import defpackage.NX;
import defpackage.UE2;
import defpackage.WE2;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ FirebaseMessaging lambda$getComponents$0(C3345cN1 c3345cN1, BN bn) {
        C1678Qd0 c1678Qd0 = (C1678Qd0) bn.b(C1678Qd0.class);
        AbstractC9355yo2.m(bn.b(InterfaceC2406Xd0.class));
        return new FirebaseMessaging(c1678Qd0, bn.f(NX.class), bn.f(InterfaceC8825wq0.class), (InterfaceC2198Vd0) bn.b(InterfaceC2198Vd0.class), bn.g(c3345cN1), (InterfaceC6408no2) bn.b(InterfaceC6408no2.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C7092qN> getComponents() {
        C3345cN1 c3345cN1 = new C3345cN1(UE2.class, WE2.class);
        C6824pN c6824pNB = C7092qN.b(FirebaseMessaging.class);
        c6824pNB.a = LIBRARY_NAME;
        c6824pNB.a(JY.a(C1678Qd0.class));
        c6824pNB.a(new JY(0, 0, InterfaceC2406Xd0.class));
        c6824pNB.a(new JY(0, 1, NX.class));
        c6824pNB.a(new JY(0, 1, InterfaceC8825wq0.class));
        c6824pNB.a(JY.a(InterfaceC2198Vd0.class));
        c6824pNB.a(new JY(c3345cN1, 0, 1));
        c6824pNB.a(JY.a(InterfaceC6408no2.class));
        c6824pNB.f = new C6864pX(c3345cN1, 1);
        if (!(c6824pNB.d == 0)) {
            throw new IllegalStateException("Instantiation type has already been set.");
        }
        c6824pNB.d = 1;
        return Arrays.asList(c6824pNB.b(), AbstractC7718sh3.j(LIBRARY_NAME, "24.1.2"));
    }
}
