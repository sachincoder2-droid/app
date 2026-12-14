package defpackage;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: pW1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6862pW1 {
    public final Context a;
    public final String c;
    public Executor g;
    public Executor h;
    public InterfaceC1724Qo2 i;
    public boolean j;
    public boolean m;
    public HashSet q;
    public final Class b = WorkDatabase.class;
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final int k = 1;
    public boolean l = true;
    public final long n = -1;
    public final C5050ik o = new C5050ik(2);
    public final LinkedHashSet p = new LinkedHashSet();

    public C6862pW1(Context context, String str) {
        this.a = context;
        this.c = str;
    }

    public final void a(AbstractC7979tg1... abstractC7979tg1Arr) {
        if (this.q == null) {
            this.q = new HashSet();
        }
        for (AbstractC7979tg1 abstractC7979tg1 : abstractC7979tg1Arr) {
            this.q.add(Integer.valueOf(abstractC7979tg1.a));
            this.q.add(Integer.valueOf(abstractC7979tg1.b));
        }
        this.o.a((AbstractC7979tg1[]) Arrays.copyOf(abstractC7979tg1Arr, abstractC7979tg1Arr.length));
    }
}
