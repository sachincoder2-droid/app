package defpackage;

/* JADX INFO: renamed from: rQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7371rQ {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C7371rQ(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public final void a() {
        switch (this.a) {
            case 0:
                ((C7639sQ) this.b).z--;
                break;
            default:
                ((C3433ch2) this.b).j--;
                break;
        }
    }

    public final void b() {
        switch (this.a) {
            case 0:
                ((C7639sQ) this.b).z++;
                break;
            default:
                ((C3433ch2) this.b).j++;
                break;
        }
    }
}
