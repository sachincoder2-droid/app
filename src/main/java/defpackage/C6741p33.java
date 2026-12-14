package defpackage;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: renamed from: p33, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6741p33 implements Map, Serializable {
    public final /* synthetic */ int O;
    public final transient Object[] P;
    public transient AbstractCollection Q;
    public transient AbstractCollection R;
    public transient AbstractCollection S;

    public /* synthetic */ C6741p33(Object[] objArr, int i) {
        this.O = i;
        this.P = objArr;
    }

    @Override // java.util.Map
    public final void clear() {
        switch (this.O) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        switch (this.O) {
            case 0:
                return get(obj) != null;
            default:
                return get(obj) != null;
        }
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        switch (this.O) {
            case 0:
                C6205n33 c6205n33 = (C6205n33) this.S;
                if (c6205n33 == null) {
                    c6205n33 = new C6205n33(this.P, 1);
                    this.S = c6205n33;
                }
                return c6205n33.contains(obj);
            default:
                Wi3 wi3 = (Wi3) this.S;
                if (wi3 == null) {
                    wi3 = new Wi3(this.P, 1);
                    this.S = wi3;
                }
                return wi3.contains(obj);
        }
    }

    @Override // java.util.Map
    public final Set entrySet() {
        switch (this.O) {
            case 0:
                C5133j33 c5133j33 = (C5133j33) this.Q;
                if (c5133j33 != null) {
                    return c5133j33;
                }
                C5133j33 c5133j34 = new C5133j33(this, this.P);
                this.Q = c5133j34;
                return c5133j34;
            default:
                C8527vi3 c8527vi3 = (C8527vi3) this.Q;
                if (c8527vi3 != null) {
                    return c8527vi3;
                }
                C8527vi3 c8527vi4 = new C8527vi3(this, this.P);
                this.Q = c8527vi4;
                return c8527vi4;
        }
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        switch (this.O) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (obj instanceof Map) {
                    return entrySet().equals(((Map) obj).entrySet());
                }
                return false;
            default:
                if (this == obj) {
                    return true;
                }
                if (obj instanceof Map) {
                    return entrySet().equals(((Map) obj).entrySet());
                }
                return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0026  */
    /* JADX WARN: Code duplicated, block: B:6:0x0008  */
    @Override // java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        Object obj3;
        switch (this.O) {
            case 0:
                if (obj == null) {
                    obj2 = null;
                } else {
                    Object[] objArr = this.P;
                    Object obj4 = objArr[0];
                    Objects.requireNonNull(obj4);
                    if (obj4.equals(obj)) {
                        obj2 = objArr[1];
                        Objects.requireNonNull(obj2);
                    } else {
                        obj2 = null;
                    }
                }
                if (obj2 == null) {
                    return null;
                }
                return obj2;
            default:
                if (obj == null) {
                    obj3 = null;
                } else {
                    Object[] objArr2 = this.P;
                    Object obj5 = objArr2[0];
                    obj5.getClass();
                    if (obj5.equals(obj)) {
                        obj3 = objArr2[1];
                        obj3.getClass();
                    } else {
                        obj3 = null;
                    }
                }
                if (obj3 == null) {
                    return null;
                }
                return obj3;
        }
    }

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                Object obj3 = get(obj);
                return obj3 != null ? obj3 : obj2;
            default:
                Object obj4 = get(obj);
                return obj4 != null ? obj4 : obj2;
        }
    }

    @Override // java.util.Map
    public final int hashCode() {
        switch (this.O) {
            case 0:
                C5133j33 c5133j33 = (C5133j33) this.Q;
                if (c5133j33 == null) {
                    c5133j33 = new C5133j33(this, this.P);
                    this.Q = c5133j33;
                }
                return AbstractC4505gh3.f(c5133j33);
            default:
                C8527vi3 c8527vi3 = (C8527vi3) this.Q;
                if (c8527vi3 == null) {
                    c8527vi3 = new C8527vi3(this, this.P);
                    this.Q = c8527vi3;
                }
                Iterator it = c8527vi3.iterator();
                int iHashCode = 0;
                while (true) {
                    Fd3 fd3 = (Fd3) it;
                    if (!fd3.hasNext()) {
                        return iHashCode;
                    }
                    Object next = fd3.next();
                    iHashCode += next != null ? next.hashCode() : 0;
                }
                break;
        }
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        switch (this.O) {
            case 0:
                return false;
            default:
                return size() == 0;
        }
    }

    @Override // java.util.Map
    public final Set keySet() {
        switch (this.O) {
            case 0:
                C5669l33 c5669l33 = (C5669l33) this.R;
                if (c5669l33 != null) {
                    return c5669l33;
                }
                C5669l33 c5669l34 = new C5669l33(this, new C6205n33(this.P, 0));
                this.R = c5669l34;
                return c5669l34;
            default:
                Hi3 hi3 = (Hi3) this.R;
                if (hi3 != null) {
                    return hi3;
                }
                Hi3 hi4 = new Hi3(this, new Wi3(this.P, 0));
                this.R = hi4;
                return hi4;
        }
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        switch (this.O) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        switch (this.O) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final int size() {
        switch (this.O) {
        }
        return 1;
    }

    public final String toString() {
        switch (this.O) {
            case 0:
                boolean z = true;
                StringBuilder sb = new StringBuilder((int) Math.min(((long) 1) * 8, 1073741824L));
                sb.append('{');
                for (Map.Entry entry : (C5133j33) entrySet()) {
                    if (!z) {
                        sb.append(", ");
                    }
                    sb.append(entry.getKey());
                    sb.append('=');
                    sb.append(entry.getValue());
                    z = false;
                }
                sb.append('}');
                return sb.toString();
            default:
                StringBuilder sb2 = new StringBuilder((int) Math.min(((long) 1) * 8, 1073741824L));
                sb2.append('{');
                boolean z2 = true;
                for (Map.Entry entry2 : entrySet()) {
                    if (!z2) {
                        sb2.append(", ");
                    }
                    sb2.append(entry2.getKey());
                    sb2.append('=');
                    sb2.append(entry2.getValue());
                    z2 = false;
                }
                sb2.append('}');
                return sb2.toString();
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        switch (this.O) {
            case 0:
                C6205n33 c6205n33 = (C6205n33) this.S;
                if (c6205n33 != null) {
                    return c6205n33;
                }
                C6205n33 c6205n34 = new C6205n33(this.P, 1);
                this.S = c6205n34;
                return c6205n34;
            default:
                Wi3 wi3 = (Wi3) this.S;
                if (wi3 != null) {
                    return wi3;
                }
                Wi3 wi4 = new Wi3(this.P, 1);
                this.S = wi4;
                return wi4;
        }
    }
}
