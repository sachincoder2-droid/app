package defpackage;

/* JADX INFO: loaded from: classes.dex */
public class BB1 extends AbstractC4312g0 implements LB1 {
    public static final BB1 Q = new BB1(C6795pF2.e, 0);
    public final C6795pF2 O;
    public final int P;

    public BB1(C6795pF2 c6795pF2, int i) {
        this.O = c6795pF2;
        this.P = i;
    }

    @Override // defpackage.LB1
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public DB1 g() {
        return new DB1(this);
    }

    public final BB1 b(Object obj, ZN0 zn0) {
        C5062in c5062inU = this.O.u(obj, obj != null ? obj.hashCode() : 0, 0, zn0);
        return c5062inU == null ? this : new BB1((C6795pF2) c5062inU.b, this.P + c5062inU.a);
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.O.d(obj, obj != null ? obj.hashCode() : 0, 0);
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        return this.O.g(obj, obj != null ? obj.hashCode() : 0, 0);
    }
}
