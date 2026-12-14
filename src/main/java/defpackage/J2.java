package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class J2 {
    public AbstractC7301r83 a;

    public final void a(Object obj) {
        UG2 ug2;
        AbstractC7301r83 abstractC7301r83 = this.a;
        if (abstractC7301r83 != null) {
            abstractC7301r83.f(obj);
            ug2 = UG2.a;
        } else {
            ug2 = null;
        }
        if (ug2 == null) {
            throw new IllegalStateException("Launcher has not been initialized".toString());
        }
    }
}
