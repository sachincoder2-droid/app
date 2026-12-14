package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.graphics.SurfaceTexture;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.view.Surface;

/* JADX INFO: renamed from: Bz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0206Bz implements InterfaceC7379rS {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ C0206Bz(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002b A[PHI: r1
  0x002b: PHI (r1v17 android.database.Cursor) = (r1v14 android.database.Cursor), (r1v18 android.database.Cursor) binds: [B:24:0x004e, B:10:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:27:0x0053  */
    /* JADX WARN: Code duplicated, block: B:28:0x0064  */
    /* JADX WARN: Code duplicated, block: B:31:0x006a  */
    @Override // defpackage.InterfaceC7379rS
    public final void a(Object obj) throws Throwable {
        Cursor cursorQuery;
        String string;
        switch (this.a) {
            case 0:
                ((Surface) this.b).release();
                ((SurfaceTexture) this.c).release();
                return;
            case 1:
                C8157uL1 c8157uL1 = (C8157uL1) obj;
                ((C8890x5) this.b).C(c8157uL1);
                NY ny = (NY) this.c;
                Re3.f("Pending request should be null", ((C8157uL1) ny.Q) == null);
                ny.Q = c8157uL1;
                return;
            case 2:
                KX kx = (KX) this.b;
                kx.getClass();
                C0377Dp2 c0377Dp2 = (C0377Dp2) this.c;
                c0377Dp2.close();
                Surface surface = (Surface) kx.h.remove(c0377Dp2);
                if (surface != null) {
                    C1535Ot1 c1535Ot1 = kx.a;
                    c1535Ot1.d(true);
                    c1535Ot1.c();
                    c1535Ot1.r(surface, true);
                    return;
                }
                return;
            case 3:
                Throwable th = (Throwable) obj;
                VO1 vo1 = (VO1) this.b;
                if (vo1.R == null) {
                    if (th instanceof W50) {
                        vo1.Z = 5;
                    } else {
                        vo1.Z = 6;
                    }
                    vo1.R = th;
                    vo1.F();
                    ((C3229bx) this.c).b(null);
                    return;
                }
                return;
            default:
                Uri uri = (Uri) obj;
                if (uri.equals(Uri.EMPTY)) {
                    return;
                }
                Cursor cursor = null;
                try {
                    cursorQuery = ((C9572zd1) this.b).P.c.query(uri, new String[]{"_data"}, null, null, null);
                    if (cursorQuery == null) {
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        string = null;
                    } else {
                        try {
                            try {
                                int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("_data");
                                cursorQuery.moveToFirst();
                                string = cursorQuery.getString(columnIndexOrThrow);
                                cursorQuery.close();
                            } catch (Throwable th2) {
                                th = th2;
                                cursor = cursorQuery;
                                if (cursor != null) {
                                    cursor.close();
                                }
                                throw th;
                            }
                        } catch (RuntimeException e) {
                            e = e;
                            uri.toString();
                            e.toString();
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            string = null;
                            if (string != null) {
                                MediaScannerConnection.scanFile((Context) this.c, new String[]{string}, null, new QO1());
                                return;
                            } else {
                                uri.toString();
                                return;
                            }
                        }
                    }
                } catch (RuntimeException e2) {
                    e = e2;
                    cursorQuery = null;
                } catch (Throwable th3) {
                    th = th3;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
                if (string != null) {
                    MediaScannerConnection.scanFile((Context) this.c, new String[]{string}, null, new QO1());
                    return;
                } else {
                    uri.toString();
                    return;
                }
        }
    }
}
