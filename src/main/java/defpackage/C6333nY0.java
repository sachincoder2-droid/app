package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: renamed from: nY0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C6333nY0 extends AbstractC3776e0 {
    public final /* synthetic */ int O = 1;
    public final Object P;

    public C6333nY0(List list) {
        this.P = list;
    }

    @Override // defpackage.J, java.util.Collection, java.util.Set
    public /* bridge */ boolean contains(Object obj) {
        switch (this.O) {
            case 0:
                if (obj instanceof String) {
                    return super.contains((String) obj);
                }
                return false;
            default:
                return super.contains(obj);
        }
    }

    @Override // defpackage.J
    public final int d() {
        switch (this.O) {
            case 0:
                return ((C6869pY0) this.P).a.groupCount() + 1;
            default:
                return ((List) this.P).size();
        }
    }

    @Override // java.util.List
    public final Object get(int i) {
        switch (this.O) {
            case 0:
                String strGroup = ((C6869pY0) this.P).a.group(i);
                return strGroup == null ? "" : strGroup;
            default:
                return ((List) this.P).get(AbstractC6552oM.y(i, this));
        }
    }

    @Override // defpackage.AbstractC3776e0, java.util.List
    public /* bridge */ int indexOf(Object obj) {
        switch (this.O) {
            case 0:
                if (obj instanceof String) {
                    return super.indexOf((String) obj);
                }
                return -1;
            default:
                return super.indexOf(obj);
        }
    }

    @Override // defpackage.AbstractC3776e0, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        switch (this.O) {
            case 1:
                return new XU1(this, 0);
            default:
                return super.iterator();
        }
    }

    @Override // defpackage.AbstractC3776e0, java.util.List
    public /* bridge */ int lastIndexOf(Object obj) {
        switch (this.O) {
            case 0:
                if (obj instanceof String) {
                    return super.lastIndexOf((String) obj);
                }
                return -1;
            default:
                return super.lastIndexOf(obj);
        }
    }

    @Override // defpackage.AbstractC3776e0, java.util.List
    public ListIterator listIterator() {
        switch (this.O) {
            case 1:
                return new XU1(this, 0);
            default:
                return super.listIterator();
        }
    }

    public C6333nY0(C6869pY0 c6869pY0) {
        this.P = c6869pY0;
    }

    @Override // defpackage.AbstractC3776e0, java.util.List
    public ListIterator listIterator(int i) {
        switch (this.O) {
            case 1:
                return new XU1(this, i);
            default:
                return super.listIterator(i);
        }
    }
}
