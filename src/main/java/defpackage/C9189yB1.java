package defpackage;

/* JADX INFO: renamed from: yB1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9189yB1 extends DB1 {
    public C9457zB1 U;

    @Override // defpackage.DB1, defpackage.KB1
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final C9457zB1 build() {
        C6795pF2 c6795pF2 = this.Q;
        C9457zB1 c9457zB1 = this.U;
        if (c6795pF2 != c9457zB1.O) {
            this.P = new UF0(4);
            c9457zB1 = new C9457zB1(this.Q, this.T);
        }
        this.U = c9457zB1;
        return c9457zB1;
    }

    @Override // defpackage.DB1, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof GM1) {
            return super.containsKey((GM1) obj);
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof RJ2) {
            return super.containsValue((RJ2) obj);
        }
        return false;
    }

    @Override // defpackage.DB1, java.util.AbstractMap, java.util.Map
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

    @Override // defpackage.DB1, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        if (obj instanceof GM1) {
            return (RJ2) super.remove((GM1) obj);
        }
        return null;
    }
}
