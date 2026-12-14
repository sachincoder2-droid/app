package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;
import java.util.Set;

/* JADX INFO: renamed from: Ew1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0508Ew1 {
    public static final C6718oz0 p = new C6718oz0();
    public final Context a;
    public final C3724dn b;
    public final UK2 c;
    public final TextView d;
    public final FrameLayout e;
    public final C5732lI f;
    public long g;
    public final C0088Av1 h;
    public final C9636zs i;
    public final Handler j;
    public EnumC5004ia1 k;
    public EnumC6382ni1 l;
    public float m;
    public boolean n;
    public final RunnableC5804la o;

    public C0508Ew1(Context context, C3724dn c3724dn, Set set) {
        this.a = context;
        this.b = c3724dn;
        UK2 uk2 = new UK2(context);
        uk2.setTraceTag("overlay");
        this.c = uk2;
        TextView textView = new TextView(context);
        textView.setText(AbstractC8765wc3.h(textView.getContext(), R.string.shell_orb_mic_off, new Object[0]));
        textView.setTextColor(-1);
        textView.setTypeface(textView.getTypeface(), 1);
        textView.setTextSize(2, 10.0f);
        int iA = a(10);
        int iA2 = a(4);
        textView.setPadding(iA, iA2, iA, iA2);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(a(12));
        gradientDrawable.setColor(Color.argb(190, 0, 0, 0));
        textView.setBackground(gradientDrawable);
        textView.setVisibility(8);
        this.d = textView;
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(uk2, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = a(6);
        frameLayout.addView(textView, layoutParams);
        this.e = frameLayout;
        this.f = new C5732lI(set, 0L, 0L, C2683Zu1.U, "overlay", 30);
        C4527gn c4527gn = (C4527gn) MayaForegroundService.P6.O.getValue();
        this.g = c4527gn != null ? c4527gn.a : 0L;
        this.h = new C0088Av1();
        this.i = new C9636zs();
        this.j = new Handler(Looper.getMainLooper());
        this.k = EnumC5004ia1.O;
        this.l = EnumC6382ni1.P;
        this.o = new RunnableC5804la(this, 10);
        uk2.setOnOneShotFinished(new C0300Cw1(this, 0));
        uk2.setOnFailed(new C0300Cw1(this, 1));
    }

    public final int a(int i) {
        return (int) (i * this.a.getResources().getDisplayMetrics().density);
    }

    public final void b() {
        this.n = false;
        this.j.removeCallbacks(this.o);
        UK2 uk2 = this.c;
        uk2.f();
        uk2.j();
    }
}
