package defpackage;

import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class KV extends ContentObserver {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KV(C2053Tt c2053Tt, Handler handler) {
        super(handler);
        this.b = c2053Tt;
    }

    @Override // android.database.ContentObserver
    public boolean deliverSelfNotifications() {
        switch (this.a) {
            case 0:
                return true;
            default:
                return super.deliverSelfNotifications();
        }
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z, Uri uri) {
        switch (this.a) {
            case 1:
                ((InterfaceC8659wD) this.b).s(UG2.a);
                break;
            default:
                super.onChange(z, uri);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KV(MV mv) {
        super(new Handler());
        this.b = mv;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        Cursor cursor;
        switch (this.a) {
            case 0:
                MV mv = (MV) this.b;
                if (mv.P && (cursor = mv.Q) != null && !cursor.isClosed()) {
                    mv.O = mv.Q.requery();
                    break;
                }
                break;
            default:
                super.onChange(z);
                break;
        }
    }
}
