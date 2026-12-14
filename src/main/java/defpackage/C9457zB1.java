package defpackage;

/* JADX INFO: renamed from: zB1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9457zB1 extends BB1 implements AB1 {
    public static final C9457zB1 R = new C9457zB1(C6795pF2.e, 0);

    @Override // defpackage.BB1
    /* JADX INFO: renamed from: a */
    public final DB1 g() {
        C9189yB1 c9189yB1 = new C9189yB1(this);
        c9189yB1.U = this;
        return c9189yB1;
    }

    @Override // defpackage.BB1, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof GM1) {
            return super.containsKey((GM1) obj);
        }
        return false;
    }

    @Override // defpackage.AbstractC4312g0, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof RJ2) {
            return super.containsValue((RJ2) obj);
        }
        return false;
    }

    @Override // defpackage.BB1, defpackage.LB1
    public final KB1 g() {
        C9189yB1 c9189yB1 = new C9189yB1(this);
        c9189yB1.U = this;
        return c9189yB1;
    }

    @Override // defpackage.BB1, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof GM1) {
            return (RJ2) super.get((GM1) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof GM1) ? obj2 : (RJ2) super.getOrDefault((GM1) obj, (RJ2) obj2);
    }
}
