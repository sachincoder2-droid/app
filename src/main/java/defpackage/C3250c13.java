package defpackage;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.RandomAccess;

/* JADX INFO: renamed from: c13, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3250c13 implements Iterator {
    public final /* synthetic */ int O = 0;
    public final Iterator P;
    public Object Q;
    public final /* synthetic */ Object R;

    public C3250c13(C4589h13 c4589h13, Iterator it) {
        this.P = it;
        this.R = c4589h13;
    }

    public void a() {
        C7802t13 c7802t13 = (C7802t13) this.R;
        c7802t13.e();
        if (c7802t13.P != ((Collection) this.Q)) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.O) {
            case 0:
                break;
            case 1:
                break;
            default:
                a();
                break;
        }
        return this.P.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.O) {
            case 0:
                Map.Entry entry = (Map.Entry) this.P.next();
                this.Q = (Collection) entry.getValue();
                Object key = entry.getKey();
                Collection collection = (Collection) entry.getValue();
                F13 f13 = ((C3785e13) this.R).R;
                f13.getClass();
                List list = (List) collection;
                return new C7004q23(key, list instanceof RandomAccess ? new C5123j13(f13, key, list, null) : new C7802t13(f13, key, list, null));
            case 1:
                Map.Entry entry2 = (Map.Entry) this.P.next();
                this.Q = entry2;
                return entry2.getKey();
            default:
                a();
                return this.P.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.O) {
            case 0:
                Zg3.g("no calls to next() since the last call to remove()", ((Collection) this.Q) != null);
                this.P.remove();
                ((C3785e13) this.R).R.R -= ((Collection) this.Q).size();
                ((Collection) this.Q).clear();
                this.Q = null;
                break;
            case 1:
                Zg3.g("no calls to next() since the last call to remove()", ((Map.Entry) this.Q) != null);
                Collection collection = (Collection) ((Map.Entry) this.Q).getValue();
                this.P.remove();
                ((C4589h13) this.R).P.R -= collection.size();
                collection.clear();
                this.Q = null;
                break;
            default:
                this.P.remove();
                C7802t13 c7802t13 = (C7802t13) this.R;
                c7802t13.S.R--;
                c7802t13.f();
                break;
        }
    }

    public C3250c13(C7802t13 c7802t13, ListIterator listIterator) {
        this.R = c7802t13;
        this.Q = c7802t13.P;
        this.P = listIterator;
    }

    public C3250c13(C3785e13 c3785e13) {
        this.R = c3785e13;
        this.P = c3785e13.Q.entrySet().iterator();
    }

    public C3250c13(C7802t13 c7802t13) {
        Iterator it;
        this.R = c7802t13;
        Collection collection = c7802t13.P;
        this.Q = collection;
        if (collection instanceof List) {
            it = ((List) collection).listIterator();
        } else {
            it = collection.iterator();
        }
        this.P = it;
    }
}
