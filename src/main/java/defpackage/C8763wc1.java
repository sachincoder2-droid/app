package defpackage;

import android.app.assist.AssistContent;
import android.app.assist.AssistStructure;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.service.voice.VoiceInteractionSession;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.getmaya.android.core.MayaForegroundService;
import java.io.ByteArrayOutputStream;
import java.util.LinkedHashSet;

/* JADX INFO: renamed from: wc1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8763wc1 extends VoiceInteractionSession {
    public final Handler O;
    public boolean P;
    public final RunnableC8495vc1 Q;

    public C8763wc1(Context context) {
        super(context);
        this.O = new Handler(Looper.getMainLooper());
        this.Q = new RunnableC8495vc1(this, 0);
    }

    public static String a(AssistStructure assistStructure) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        C5230jQ1 c5230jQ1 = new C5230jQ1();
        c5230jQ1.O = 500;
        int windowNodeCount = assistStructure.getWindowNodeCount();
        for (int i = 0; i < windowNodeCount; i++) {
            AssistStructure.ViewNode rootViewNode = assistStructure.getWindowNodeAt(i).getRootViewNode();
            if (rootViewNode != null) {
                b(c5230jQ1, linkedHashSet, rootViewNode);
            }
        }
        if (linkedHashSet.isEmpty()) {
            return null;
        }
        String strQ = AbstractC6552oM.Q(linkedHashSet, " | ", null, null, null, 62);
        return strQ.length() <= 1200 ? strQ : AbstractC5868ln2.p0(1200, strQ).concat("…");
    }

    public static final void b(C5230jQ1 c5230jQ1, LinkedHashSet linkedHashSet, AssistStructure.ViewNode viewNode) {
        String string;
        String string2;
        String string3;
        String string4;
        int i = c5230jQ1.O;
        c5230jQ1.O = i - 1;
        if (i <= 0) {
            return;
        }
        if (viewNode.getVisibility() == 0) {
            CharSequence text = viewNode.getText();
            if (text != null && (string3 = text.toString()) != null && (string4 = AbstractC5868ln2.s0(string3).toString()) != null) {
                if (string4.length() <= 0) {
                    string4 = null;
                }
                if (string4 != null) {
                    linkedHashSet.add(string4);
                }
            }
            CharSequence contentDescription = viewNode.getContentDescription();
            if (contentDescription != null && (string = contentDescription.toString()) != null && (string2 = AbstractC5868ln2.s0(string).toString()) != null) {
                String str = string2.length() > 0 ? string2 : null;
                if (str != null) {
                    linkedHashSet.add(str);
                }
            }
        }
        int childCount = viewNode.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            b(c5230jQ1, linkedHashSet, viewNode.getChildAt(i2));
        }
    }

    public final void c(String str) {
        if (this.P) {
            return;
        }
        this.P = true;
        GD0 gd0 = MayaForegroundService.T5;
        Context context = getContext();
        GD0.G(context, new Intent(context, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.ASSIST_WAKE").putExtra("extra_text", str));
        this.O.postDelayed(new RunnableC8495vc1(this, 1), 1400L);
    }

    @Override // android.service.voice.VoiceInteractionSession
    public final void onBackPressed() {
        hide();
    }

    @Override // android.service.voice.VoiceInteractionSession
    public final View onCreateContentView() {
        TextView textView = new TextView(getContext());
        textView.setText("🎙️ MAYA sun rahi hai…");
        textView.setTextColor(-1);
        textView.setTextSize(14.0f);
        textView.setPadding(48, 28, 48, 28);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(60.0f);
        gradientDrawable.setColor(Color.parseColor("#E6101828"));
        gradientDrawable.setStroke(2, Color.parseColor("#4053E8F5"));
        textView.setBackground(gradientDrawable);
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setOnClickListener(new ViewOnClickListenerC7685sb0(this, 1));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 81);
        layoutParams.bottomMargin = 180;
        frameLayout.addView(textView, layoutParams);
        return frameLayout;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0034  */
    /* JADX WARN: Code duplicated, block: B:34:0x0053  */
    @Override // android.service.voice.VoiceInteractionSession
    public final void onHandleAssist(Bundle bundle, AssistStructure assistStructure, AssistContent assistContent) {
        Object nu1;
        Object objA;
        Object nu2;
        Object string;
        String strConcat;
        this.O.removeCallbacks(this.Q);
        if (assistStructure != null) {
            try {
                objA = a(assistStructure);
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
        } else {
            objA = null;
        }
        nu1 = objA;
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        String str = (String) nu1;
        if (assistContent != null) {
            try {
                Uri webUri = assistContent.getWebUri();
                if (webUri != null) {
                    string = webUri.toString();
                } else {
                    string = null;
                }
            } catch (Throwable th2) {
                nu2 = new NU1(th2);
            }
        } else {
            string = null;
        }
        nu2 = string;
        if (nu2 instanceof NU1) {
            nu2 = null;
        }
        String str2 = (String) nu2;
        if (str2 == null) {
            strConcat = null;
        } else {
            if (!(!AbstractC8011tn2.o(str2))) {
                str2 = null;
            }
            if (str2 != null) {
                strConcat = "PAGE: ".concat(str2);
            } else {
                strConcat = null;
            }
        }
        String strQ = AbstractC6552oM.Q(AbstractC0450Ei.A(new String[]{strConcat, str}), "  ", null, null, null, 62);
        c(AbstractC8011tn2.o(strQ) ? null : strQ);
    }

    @Override // android.service.voice.VoiceInteractionSession
    public final void onHandleScreenshot(Bitmap bitmap) {
        if (bitmap == null) {
            return;
        }
        try {
            if (bitmap.getWidth() > 1280) {
                bitmap = Bitmap.createScaledBitmap(bitmap, 1280, (int) ((((long) bitmap.getHeight()) * ((long) 1280)) / ((long) bitmap.getWidth())), true);
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.JPEG, 70, byteArrayOutputStream);
            GD0 gd0 = MayaForegroundService.T5;
            MayaForegroundService.I7 = byteArrayOutputStream.toByteArray();
            MayaForegroundService.J7 = System.currentTimeMillis();
        } catch (Throwable unused) {
        }
    }

    @Override // android.service.voice.VoiceInteractionSession
    public final void onHide() {
        this.O.removeCallbacksAndMessages(null);
        super.onHide();
    }

    @Override // android.service.voice.VoiceInteractionSession
    public final void onShow(Bundle bundle, int i) {
        super.onShow(bundle, i);
        this.P = false;
        this.O.postDelayed(this.Q, 900L);
    }
}
