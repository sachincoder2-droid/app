package defpackage;

import android.content.ContentValues;
import android.net.Uri;
import android.view.Surface;

/* JADX INFO: renamed from: Vy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2281Vy implements InterfaceC7379rS {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C2281Vy(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.InterfaceC7379rS
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                AbstractC7354rL2 abstractC7354rL2 = (AbstractC7354rL2) obj;
                if (abstractC7354rL2 instanceof C6819pL2) {
                    PU pu = (InterfaceC4414gN) this.b;
                    if (!((C5181jE0) pu).h0()) {
                        ((C4682hN) pu).j0(abstractC7354rL2);
                    }
                }
                break;
            case 1:
                C5325jm c5325jm = (C5325jm) obj;
                C7889tL1 c7889tL1 = (C7889tL1) this.b;
                c7889tL1.getClass();
                if (!c5325jm.a.f.g) {
                    c7889tL1.a.execute(new RunnableC6485o60(24, c7889tL1, c5325jm));
                    break;
                }
                break;
            case 2:
                ((VO1) this.b).F = (Uri) obj;
                break;
            case 3:
                Uri uri = (Uri) obj;
                if (!uri.equals(Uri.EMPTY)) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("is_pending", (Integer) 0);
                    ((C9572zd1) this.b).P.c.update(uri, contentValues, null, null);
                    break;
                }
                break;
            case 4:
                C8379vA c8379vA = (C8379vA) this.b;
                if (c8379vA != null) {
                    c8379vA.d();
                }
                break;
            case 5:
                ((C3229bx) this.b).b((C0154Bm) obj);
                break;
            default:
                C0154Bm c0154Bm = (C0154Bm) obj;
                C5207jK2 c5207jK2 = (C5207jK2) this.b;
                c5207jK2.getClass();
                c0154Bm.b.hashCode();
                Surface surface = (Surface) c5207jK2.U;
                Surface surface2 = c0154Bm.b;
                if (surface2 != surface) {
                    surface2.release();
                } else {
                    c5207jK2.U = null;
                    ((C3229bx) c5207jK2.b0).b((C8360v60) c5207jK2.T);
                    c5207jK2.c();
                }
                break;
        }
    }
}
