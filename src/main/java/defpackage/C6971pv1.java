package defpackage;

import java.util.RandomAccess;

/* JADX INFO: renamed from: pv1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C6971pv1 extends AbstractC3776e0 implements RandomAccess {
    public final C1849Ru[] O;
    public final int[] P;

    public C6971pv1(C1849Ru[] c1849RuArr, int[] iArr) {
        this.O = c1849RuArr;
        this.P = iArr;
    }

    @Override // defpackage.J, java.util.Collection, java.util.Set
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof C1849Ru) {
            return super.contains((C1849Ru) obj);
        }
        return false;
    }

    @Override // defpackage.J
    public final int d() {
        return this.O.length;
    }

    @Override // java.util.List
    public final Object get(int i) {
        return this.O[i];
    }

    @Override // defpackage.AbstractC3776e0, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof C1849Ru) {
            return super.indexOf((C1849Ru) obj);
        }
        return -1;
    }

    @Override // defpackage.AbstractC3776e0, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof C1849Ru) {
            return super.lastIndexOf((C1849Ru) obj);
        }
        return -1;
    }
}
