package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class FB1 extends AbstractC5114j0 {
    public final /* synthetic */ int O;
    public final DB1 P;

    public /* synthetic */ FB1(int i, DB1 db1) {
        this.O = i;
        this.P = db1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.O) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.O) {
            case 0:
                this.P.clear();
                break;
            default:
                this.P.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.O) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if (!((entry instanceof Object ? entry : null) instanceof Map.Entry)) {
                    return false;
                }
                Object key = entry.getKey();
                DB1 db1 = this.P;
                Object obj2 = db1.get(key);
                if (obj2 != null) {
                    return obj2.equals(entry.getValue());
                }
                return entry.getValue() == null && db1.containsKey(entry.getKey());
            default:
                return this.P.containsKey(obj);
        }
    }

    @Override // defpackage.AbstractC5114j0
    public final int d() {
        switch (this.O) {
            case 0:
                DB1 db1 = this.P;
                db1.getClass();
                return db1.T;
            default:
                DB1 db2 = this.P;
                db2.getClass();
                return db2.T;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.O) {
            case 0:
                return new GB1(this.P);
            default:
                AbstractC7063qF2[] abstractC7063qF2Arr = new AbstractC7063qF2[8];
                for (int i = 0; i < 8; i++) {
                    abstractC7063qF2Arr[i] = new C7330rF2(1);
                }
                return new HB1(this.P, abstractC7063qF2Arr);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.O) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if ((entry instanceof Object ? entry : null) instanceof Map.Entry) {
                    return this.P.remove(entry.getKey(), entry.getValue());
                }
                return false;
            default:
                DB1 db1 = this.P;
                if (!db1.containsKey(obj)) {
                    return false;
                }
                db1.remove(obj);
                return true;
        }
    }
}
