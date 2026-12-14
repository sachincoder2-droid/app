package com.getmaya.android.relay;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.widget.Toast;
import com.getmaya.android.R;
import defpackage.AX;
import defpackage.AbstractC1743Qt1;
import defpackage.AbstractC5030if3;
import defpackage.AbstractC5651l00;
import defpackage.AbstractC6552oM;
import defpackage.AbstractC6820pM;
import defpackage.AbstractC8746wY2;
import defpackage.AbstractC8765wc3;
import defpackage.AbstractC8996xU0;
import defpackage.BG2;
import defpackage.C5124j2;
import defpackage.C5434kA1;
import defpackage.C7747so2;
import defpackage.F63;
import defpackage.Q50;
import defpackage.R42;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/getmaya/android/relay/SendToPcActivity;", "Landroid/app/Activity;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
public final class SendToPcActivity extends Activity {
    public static final /* synthetic */ int O = 0;

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(BG2.i(context));
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        String action;
        super.onCreate(bundle);
        Intent intent = getIntent();
        List listJ = Q50.O;
        if (intent != null && (action = intent.getAction()) != null) {
            int iHashCode = action.hashCode();
            if (iHashCode != -1173264947) {
                if (iHashCode == -58484670 && action.equals("android.intent.action.SEND_MULTIPLE")) {
                    ArrayList parcelableArrayListExtra = Build.VERSION.SDK_INT >= 33 ? intent.getParcelableArrayListExtra("android.intent.extra.STREAM", Uri.class) : intent.getParcelableArrayListExtra("android.intent.extra.STREAM");
                    if (parcelableArrayListExtra != null) {
                        listJ = parcelableArrayListExtra;
                    }
                    listJ = AbstractC6552oM.l0(listJ, 10);
                }
            } else if (action.equals("android.intent.action.SEND")) {
                listJ = AbstractC6820pM.j(Build.VERSION.SDK_INT >= 33 ? (Uri) intent.getParcelableExtra("android.intent.extra.STREAM", Uri.class) : (Uri) intent.getParcelableExtra("android.intent.extra.STREAM"));
            }
        }
        List list = listJ;
        if (!C5124j2.f.l(this).i()) {
            Toast.makeText(this, AbstractC8765wc3.h(this, R.string.system_pcwork_share_not_linked, new Object[0]), 1).show();
            finish();
        } else {
            if (list.isEmpty()) {
                Toast.makeText(this, AbstractC8765wc3.h(this, R.string.system_pcwork_share_nothing, new Object[0]), 0).show();
                finish();
                return;
            }
            C5434kA1 c5434kA1X = C5434kA1.s.x(this);
            Context applicationContext = getApplicationContext();
            Toast.makeText(this, AbstractC8765wc3.h(this, R.string.system_pcwork_share_copying, new Object[0]), 0).show();
            C7747so2 c7747so2B = F63.b();
            AX ax = AbstractC5651l00.a;
            AbstractC5030if3.f(AbstractC8746wY2.d(AbstractC1743Qt1.b(c7747so2B, AbstractC8996xU0.a)), null, 0, new R42(list, c5434kA1X, applicationContext, this, null), 3);
        }
    }
}
