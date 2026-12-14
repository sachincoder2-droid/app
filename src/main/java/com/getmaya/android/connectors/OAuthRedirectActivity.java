package com.getmaya.android.connectors;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;
import com.getmaya.android.R;
import defpackage.AX;
import defpackage.AbstractC3806e6;
import defpackage.AbstractC5030if3;
import defpackage.AbstractC5651l00;
import defpackage.AbstractC6552oM;
import defpackage.AbstractC8011tn2;
import defpackage.AbstractC8746wY2;
import defpackage.AbstractC8765wc3;
import defpackage.AbstractC8996xU0;
import defpackage.BG2;
import defpackage.C8286up1;
import defpackage.FU0;
import java.io.File;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/getmaya/android/connectors/OAuthRedirectActivity;", "Landroid/app/Activity;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
public final class OAuthRedirectActivity extends Activity {
    public static final /* synthetic */ int O = 0;

    public final void a(Intent intent) {
        try {
            try {
                b(intent);
            } catch (Exception e) {
                File file = AbstractC3806e6.a;
                AbstractC3806e6.c("CONNECTOR oauth redirect unreadable: " + e.getMessage());
            }
        } finally {
            finish();
        }
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(BG2.i(context));
    }

    public final void b(Intent intent) {
        Uri data;
        if (intent == null || (data = intent.getData()) == null) {
            return;
        }
        if (!data.isHierarchical()) {
            AbstractC3806e6.c("CONNECTOR oauth redirect ignored — not a hierarchical URI");
            return;
        }
        String queryParameter = data.getQueryParameter("error");
        if (queryParameter != null && !AbstractC8011tn2.o(queryParameter)) {
            File file = AbstractC3806e6.a;
            AbstractC3806e6.c("CONNECTOR oauth redirect declined: ".concat(queryParameter));
            c(AbstractC8765wc3.h(this, R.string.system_oauth_cancelled, new Object[0]));
            return;
        }
        String queryParameter2 = data.getQueryParameter("code");
        String queryParameter3 = data.getQueryParameter("state");
        String str = queryParameter3 == null ? "" : queryParameter3;
        if (queryParameter2 == null || AbstractC8011tn2.o(queryParameter2)) {
            c(AbstractC8765wc3.h(this, R.string.system_oauth_incomplete, new Object[0]));
            return;
        }
        List<String> pathSegments = data.getPathSegments();
        String str2 = pathSegments != null ? (String) AbstractC6552oM.S(pathSegments) : null;
        String str3 = str2 == null ? "" : str2;
        FU0 fu0 = new FU0();
        String queryParameter4 = data.getQueryParameter("picked_file_ids");
        if (queryParameter4 != null) {
            if (!(!AbstractC8011tn2.o(queryParameter4))) {
                queryParameter4 = null;
            }
            if (queryParameter4 != null) {
                fu0.put("picked_file_ids", queryParameter4);
            }
        }
        FU0 fu0B = fu0.b();
        AX ax = AbstractC5651l00.a;
        AbstractC5030if3.f(AbstractC8746wY2.d(AbstractC8996xU0.a), null, 0, new C8286up1(this, str3, queryParameter2, str, fu0B, null), 3);
    }

    public final void c(String str) {
        Toast.makeText(getApplicationContext(), str, 0).show();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        a(getIntent());
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        a(intent);
    }
}
