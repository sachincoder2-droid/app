package com.google.firebase.ktx;

import com.google.firebase.components.ComponentRegistrar;
import defpackage.AbstractC6820pM;
import defpackage.C3345cN1;
import defpackage.C6536oI;
import defpackage.C6824pN;
import defpackage.C7092qN;
import defpackage.C8289uq0;
import defpackage.DG2;
import defpackage.H53;
import defpackage.InterfaceC1313Mq;
import defpackage.InterfaceC6941po;
import defpackage.InterfaceC7628sN0;
import defpackage.JY;
import defpackage.OY;
import defpackage.QU;
import defpackage.Rg3;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@OY
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/google/firebase/ktx/FirebaseCommonKtxRegistrar;", "Lcom/google/firebase/components/ComponentRegistrar;", "<init>", "()V", "", "LqN;", "getComponents", "()Ljava/util/List;", "com.google.firebase-firebase-common"}, k = 1, mv = {1, 8, 0})
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C7092qN> getComponents() {
        C6824pN c6824pNA = C7092qN.a(new C3345cN1(InterfaceC6941po.class, QU.class));
        c6824pNA.a(new JY(new C3345cN1(InterfaceC6941po.class, Executor.class), 1, 0));
        c6824pNA.f = H53.R;
        C7092qN c7092qNB = c6824pNA.b();
        C6824pN c6824pNA2 = C7092qN.a(new C3345cN1(InterfaceC7628sN0.class, QU.class));
        c6824pNA2.a(new JY(new C3345cN1(InterfaceC7628sN0.class, Executor.class), 1, 0));
        c6824pNA2.f = Rg3.V;
        C7092qN c7092qNB2 = c6824pNA2.b();
        C6824pN c6824pNA3 = C7092qN.a(new C3345cN1(InterfaceC1313Mq.class, QU.class));
        c6824pNA3.a(new JY(new C3345cN1(InterfaceC1313Mq.class, Executor.class), 1, 0));
        c6824pNA3.f = C6536oI.W;
        C7092qN c7092qNB3 = c6824pNA3.b();
        C6824pN c6824pNA4 = C7092qN.a(new C3345cN1(DG2.class, QU.class));
        c6824pNA4.a(new JY(new C3345cN1(DG2.class, Executor.class), 1, 0));
        c6824pNA4.f = C8289uq0.g0;
        return AbstractC6820pM.i(c7092qNB, c7092qNB2, c7092qNB3, c6824pNA4.b());
    }
}
