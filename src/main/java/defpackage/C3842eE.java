package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;

/* JADX INFO: renamed from: eE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3842eE extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC6123mk1 Q;
    public final /* synthetic */ Context R;
    public final /* synthetic */ InterfaceC6123mk1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3842eE(int i, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, Context context) {
        super(1);
        this.P = i;
        this.Q = interfaceC6123mk1;
        this.R = context;
        this.S = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        Object nu1;
        switch (this.P) {
            case 0:
                Uri uri = (Uri) obj;
                if (uri != null) {
                    this.Q.setValue(uri);
                    try {
                        Cursor cursorQuery = this.R.getContentResolver().query(uri, null, null, null, null);
                        if (cursorQuery != null) {
                            try {
                                int columnIndex = cursorQuery.getColumnIndex("_display_name");
                                nu1 = (columnIndex >= 0 && cursorQuery.moveToFirst()) ? cursorQuery.getString(columnIndex) : null;
                                AbstractC8254uh3.a(cursorQuery, null);
                                break;
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    AbstractC8254uh3.a(cursorQuery, th);
                                    throw th2;
                                }
                            }
                        } else {
                            nu1 = null;
                        }
                    } catch (Throwable th3) {
                        nu1 = new NU1(th3);
                    }
                    String lastPathSegment = (String) (nu1 instanceof NU1 ? null : nu1);
                    if (lastPathSegment == null && (lastPathSegment = uri.getLastPathSegment()) == null) {
                        lastPathSegment = "";
                    }
                    this.S.setValue(lastPathSegment);
                }
                return UG2.a;
            case 1:
                this.Q.setValue(Boolean.FALSE);
                AbstractC6190n03.m(this.R, this.S, (C7697sd2) obj);
                return UG2.a;
            case 2:
                this.Q.setValue(Boolean.FALSE);
                AbstractC6190n03.m(this.R, this.S, (C7697sd2) obj);
                return UG2.a;
            case 3:
                this.Q.setValue(null);
                AbstractC6190n03.m(this.R, this.S, (C7697sd2) obj);
                return UG2.a;
            default:
                this.Q.setValue(null);
                AbstractC6190n03.m(this.R, this.S, (C7697sd2) obj);
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3842eE(Context context, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2) {
        super(1);
        this.P = 0;
        this.R = context;
        this.Q = interfaceC6123mk1;
        this.S = interfaceC6123mk2;
    }
}
