package defpackage;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class GK0 extends AbstractC6186n0 implements HK0, RandomAccess {
    public final ArrayList P;

    static {
        new GK0(10).O = false;
    }

    public GK0(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        d();
        this.P.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.AbstractC6186n0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.P.size(), collection);
    }

    @Override // defpackage.HK0
    public final void c(C1745Qu c1745Qu) {
        d();
        this.P.add(c1745Qu);
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.AbstractC6186n0, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        d();
        this.P.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        String str;
        ArrayList arrayList = this.P;
        Object obj = arrayList.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof C1745Qu) {
            C1745Qu c1745Qu = (C1745Qu) obj;
            c1745Qu.getClass();
            Charset charset = AbstractC7049qC0.a;
            if (c1745Qu.size() == 0) {
                str = "";
            } else {
                str = new String(c1745Qu.P, c1745Qu.h(), c1745Qu.size(), charset);
            }
            int iH = c1745Qu.h();
            if (AbstractC4937iJ2.a.f(c1745Qu.P, iH, c1745Qu.size() + iH) == 0) {
                arrayList.set(i, str);
            }
        } else {
            byte[] bArr = (byte[]) obj;
            str = new String(bArr, AbstractC7049qC0.a);
            C4401gJ2 c4401gJ2 = AbstractC4937iJ2.a;
            if (AbstractC4937iJ2.a.f(bArr, 0, bArr.length) == 0) {
                arrayList.set(i, str);
            }
        }
        return str;
    }

    @Override // defpackage.HK0
    public final Object getRaw(int i) {
        return this.P.get(i);
    }

    @Override // defpackage.HK0
    public final List getUnderlyingElements() {
        return Collections.unmodifiableList(this.P);
    }

    @Override // defpackage.HK0
    public final HK0 getUnmodifiableView() {
        return this.O ? new NH2(this) : this;
    }

    @Override // defpackage.InterfaceC6781pC0
    public final InterfaceC6781pC0 mutableCopyWithCapacity(int i) {
        ArrayList arrayList = this.P;
        if (i < arrayList.size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new GK0(arrayList2);
    }

    @Override // defpackage.AbstractC6186n0, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        d();
        Object objRemove = this.P.remove(i);
        ((AbstractList) this).modCount++;
        if (objRemove instanceof String) {
            return (String) objRemove;
        }
        if (!(objRemove instanceof C1745Qu)) {
            return new String((byte[]) objRemove, AbstractC7049qC0.a);
        }
        C1745Qu c1745Qu = (C1745Qu) objRemove;
        c1745Qu.getClass();
        Charset charset = AbstractC7049qC0.a;
        if (c1745Qu.size() == 0) {
            return "";
        }
        return new String(c1745Qu.P, c1745Qu.h(), c1745Qu.size(), charset);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        d();
        Object obj2 = this.P.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof C1745Qu)) {
            return new String((byte[]) obj2, AbstractC7049qC0.a);
        }
        C1745Qu c1745Qu = (C1745Qu) obj2;
        c1745Qu.getClass();
        Charset charset = AbstractC7049qC0.a;
        if (c1745Qu.size() == 0) {
            return "";
        }
        return new String(c1745Qu.P, c1745Qu.h(), c1745Qu.size(), charset);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.P.size();
    }

    public GK0(ArrayList arrayList) {
        this.P = arrayList;
    }

    @Override // defpackage.AbstractC6186n0, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        d();
        if (collection instanceof HK0) {
            collection = ((HK0) collection).getUnderlyingElements();
        }
        boolean zAddAll = this.P.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }
}
