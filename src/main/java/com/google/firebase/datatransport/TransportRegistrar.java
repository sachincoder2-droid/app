package com.google.firebase.datatransport;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.AbstractC7718sh3;
import defpackage.BN;
import defpackage.C1953Su;
import defpackage.C3345cN1;
import defpackage.C5407k5;
import defpackage.C6824pN;
import defpackage.C7092qN;
import defpackage.C8966xM2;
import defpackage.InterfaceC4411gM0;
import defpackage.JY;
import defpackage.UE2;
import defpackage.WE2;
import defpackage.ZE2;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ WE2 lambda$getComponents$0(BN bn) {
        ZE2.b((Context) bn.b(Context.class));
        return ZE2.a().c(C1953Su.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ WE2 lambda$getComponents$1(BN bn) {
        ZE2.b((Context) bn.b(Context.class));
        return ZE2.a().c(C1953Su.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ WE2 lambda$getComponents$2(BN bn) {
        ZE2.b((Context) bn.b(Context.class));
        return ZE2.a().c(C1953Su.e);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C7092qN> getComponents() {
        C6824pN c6824pNB = C7092qN.b(WE2.class);
        c6824pNB.a = LIBRARY_NAME;
        c6824pNB.a(JY.a(Context.class));
        c6824pNB.f = new C5407k5(27);
        C7092qN c7092qNB = c6824pNB.b();
        C6824pN c6824pNA = C7092qN.a(new C3345cN1(InterfaceC4411gM0.class, WE2.class));
        c6824pNA.a(JY.a(Context.class));
        c6824pNA.f = new C5407k5(28);
        C7092qN c7092qNB2 = c6824pNA.b();
        C6824pN c6824pNA2 = C7092qN.a(new C3345cN1(UE2.class, WE2.class));
        c6824pNA2.a(JY.a(Context.class));
        c6824pNA2.f = new C8966xM2();
        return Arrays.asList(c7092qNB, c7092qNB2, c6824pNA2.b(), AbstractC7718sh3.j(LIBRARY_NAME, "18.2.0"));
    }
}
