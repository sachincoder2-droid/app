package com.google.firebase.concurrent;

import com.google.firebase.components.ComponentRegistrar;
import defpackage.C3061bJ0;
import defpackage.C3345cN1;
import defpackage.C5407k5;
import defpackage.C6824pN;
import defpackage.C7092qN;
import defpackage.DG2;
import defpackage.GN;
import defpackage.InterfaceC1313Mq;
import defpackage.InterfaceC6941po;
import defpackage.InterfaceC7628sN0;
import defpackage.Ke3;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes2.dex */
public class ExecutorsRegistrar implements ComponentRegistrar {
    public static final C3061bJ0 a = new C3061bJ0(new GN(1));
    public static final C3061bJ0 b = new C3061bJ0(new GN(2));
    public static final C3061bJ0 c = new C3061bJ0(new GN(3));
    public static final C3061bJ0 d = new C3061bJ0(new GN(4));

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        C3345cN1 c3345cN1 = new C3345cN1(InterfaceC6941po.class, ScheduledExecutorService.class);
        C3345cN1[] c3345cN1Arr = {new C3345cN1(InterfaceC6941po.class, ExecutorService.class), new C3345cN1(InterfaceC6941po.class, Executor.class)};
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(c3345cN1);
        for (C3345cN1 c3345cN2 : c3345cN1Arr) {
            Ke3.a(c3345cN2, "Null interface");
        }
        Collections.addAll(hashSet, c3345cN1Arr);
        C7092qN c7092qN = new C7092qN(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new C5407k5(9), hashSet3);
        C3345cN1 c3345cN3 = new C3345cN1(InterfaceC1313Mq.class, ScheduledExecutorService.class);
        C3345cN1[] c3345cN1Arr2 = {new C3345cN1(InterfaceC1313Mq.class, ExecutorService.class), new C3345cN1(InterfaceC1313Mq.class, Executor.class)};
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        HashSet hashSet6 = new HashSet();
        hashSet4.add(c3345cN3);
        for (C3345cN1 c3345cN4 : c3345cN1Arr2) {
            Ke3.a(c3345cN4, "Null interface");
        }
        Collections.addAll(hashSet4, c3345cN1Arr2);
        C7092qN c7092qN2 = new C7092qN(null, new HashSet(hashSet4), new HashSet(hashSet5), 0, 0, new C5407k5(10), hashSet6);
        C3345cN1 c3345cN5 = new C3345cN1(InterfaceC7628sN0.class, ScheduledExecutorService.class);
        C3345cN1[] c3345cN1Arr3 = {new C3345cN1(InterfaceC7628sN0.class, ExecutorService.class), new C3345cN1(InterfaceC7628sN0.class, Executor.class)};
        HashSet hashSet7 = new HashSet();
        HashSet hashSet8 = new HashSet();
        HashSet hashSet9 = new HashSet();
        hashSet7.add(c3345cN5);
        for (C3345cN1 c3345cN6 : c3345cN1Arr3) {
            Ke3.a(c3345cN6, "Null interface");
        }
        Collections.addAll(hashSet7, c3345cN1Arr3);
        C7092qN c7092qN3 = new C7092qN(null, new HashSet(hashSet7), new HashSet(hashSet8), 0, 0, new C5407k5(11), hashSet9);
        C6824pN c6824pNA = C7092qN.a(new C3345cN1(DG2.class, Executor.class));
        c6824pNA.f = new C5407k5(12);
        return Arrays.asList(c7092qN, c7092qN2, c7092qN3, c6824pNA.b());
    }
}
