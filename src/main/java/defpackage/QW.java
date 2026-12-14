package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class QW {
    public final Context a;
    public final String b;
    public final InterfaceC1724Qo2 c;
    public final C5050ik d;
    public final List e;
    public final boolean f;
    public final int g;
    public final Executor h;
    public final boolean i;
    public final boolean j;
    public final Set k;
    public final List l;
    public final List m;

    public QW(Context context, String str, InterfaceC1724Qo2 interfaceC1724Qo2, C5050ik c5050ik, ArrayList arrayList, boolean z, int i, Executor executor, Executor executor2, boolean z2, boolean z3, LinkedHashSet linkedHashSet, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = context;
        this.b = str;
        this.c = interfaceC1724Qo2;
        this.d = c5050ik;
        this.e = arrayList;
        this.f = z;
        this.g = i;
        this.h = executor;
        this.i = z2;
        this.j = z3;
        this.k = linkedHashSet;
        this.l = arrayList2;
        this.m = arrayList3;
    }

    public final boolean a(int i, int i2) {
        if ((i > i2 && this.j) || !this.i) {
            return false;
        }
        Set set = this.k;
        return set == null || !set.contains(Integer.valueOf(i));
    }
}
