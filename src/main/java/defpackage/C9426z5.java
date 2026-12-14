package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: z5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9426z5 extends LinearLayout {
    public InterfaceC0139Bi0 O;
    public InterfaceC0555Fi0 P;
    public InterfaceC0035Ai0 Q;
    public boolean R;
    public boolean S;
    public final float T;
    public final ImageView U;
    public final TextView V;
    public final FrameLayout W;
    public final ImageView a0;
    public final ObjectAnimator b0;
    public final ObjectAnimator c0;
    public final TextView d0;
    public final TextView e0;
    public final TextView f0;
    public final TextView g0;
    public final LinearLayout h0;
    public final LinearLayout i0;
    public final int j0;
    public float k0;
    public float l0;
    public float m0;
    public float n0;
    public boolean o0;

    public C9426z5(Context context) {
        super(context);
        this.R = true;
        this.T = getResources().getDisplayMetrics().density;
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
        imageView.setScaleType(scaleType);
        this.U = imageView;
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setTextSize(10.0f);
        textView.setTypeface(textView.getTypeface(), 1);
        textView.setGravity(17);
        textView.setPadding(b(5), b(1), b(5), b(1));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(b(8));
        gradientDrawable.setColor(-12868609);
        textView.setBackground(gradientDrawable);
        this.V = textView;
        FrameLayout frameLayout = new FrameLayout(context);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(1);
        gradientDrawable2.setColor(-267051985);
        gradientDrawable2.setStroke(b(2), -12868609);
        frameLayout.setBackground(gradientDrawable2);
        frameLayout.addView(imageView, new FrameLayout.LayoutParams(b(38), b(38), 17));
        frameLayout.addView(textView, new FrameLayout.LayoutParams(-2, -2, 81));
        this.W = frameLayout;
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        this.a0 = imageView2;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, "translationY", 0.0f, -b(3));
        objectAnimatorOfFloat.setDuration(1300L);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setRepeatMode(2);
        objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        this.b0 = objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(imageView, "rotation", -5.0f, 5.0f);
        objectAnimatorOfFloat2.setDuration(1700L);
        objectAnimatorOfFloat2.setRepeatCount(-1);
        objectAnimatorOfFloat2.setRepeatMode(2);
        objectAnimatorOfFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        this.c0 = objectAnimatorOfFloat2;
        TextView textView2 = new TextView(context);
        textView2.setTextColor(-1);
        textView2.setTextSize(13.0f);
        textView2.setTypeface(textView2.getTypeface(), 1);
        textView2.setMaxLines(1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        this.d0 = textView2;
        TextView textView3 = new TextView(context);
        textView3.setTextColor(-460036);
        textView3.setTextSize(11.5f);
        textView3.setLineSpacing(b(2), 1.0f);
        this.e0 = textView3;
        TextView textView4 = new TextView(context);
        textView4.setTextColor(-7035976);
        textView4.setTextSize(11.0f);
        textView4.setMaxLines(2);
        textView4.setEllipsize(truncateAt);
        this.f0 = textView4;
        TextView textView5 = new TextView(context);
        textView5.setTextColor(-9524993);
        textView5.setTextSize(12.0f);
        textView5.setPadding(b(10), b(8), b(10), b(8));
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setCornerRadius(b(10));
        gradientDrawable3.setColor(858141517);
        textView5.setBackground(gradientDrawable3);
        this.g0 = textView5;
        TextView textViewC = c(-13730510, AbstractC8765wc3.h(context, R.string.shell_overlay_confirm_post, new Object[0]));
        TextView textViewC2 = c(-8773857, AbstractC8765wc3.h(context, R.string.shell_overlay_cancel, new Object[0]));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams.rightMargin = b(6);
        linearLayout.addView(textViewC, layoutParams);
        linearLayout.addView(textViewC2, new LinearLayout.LayoutParams(0, -2, 1.0f));
        this.h0 = linearLayout;
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setPadding(b(12), b(9), b(12), b(9));
        GradientDrawable gradientDrawable4 = new GradientDrawable();
        gradientDrawable4.setCornerRadius(b(14));
        gradientDrawable4.setColor(-267051985);
        gradientDrawable4.setStroke(b(1), 1090519039);
        linearLayout2.setBackground(gradientDrawable4);
        this.i0 = linearLayout2;
        setOrientation(1);
        addView(frameLayout, new LinearLayout.LayoutParams(b(52), b(52)));
        I i = new I(this, 3);
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(16);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(b(22), b(22));
        layoutParams2.rightMargin = b(6);
        linearLayout3.addView(imageView2, layoutParams2);
        linearLayout3.addView(textView2, new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout2.addView(linearLayout3, (ViewGroup.LayoutParams) i.k(0));
        linearLayout2.addView(textView3, (ViewGroup.LayoutParams) i.k(5));
        linearLayout2.addView(textView4, (ViewGroup.LayoutParams) i.k(4));
        linearLayout2.addView(textView5, (ViewGroup.LayoutParams) i.k(6));
        linearLayout2.addView(linearLayout, (ViewGroup.LayoutParams) i.k(8));
        addView(linearLayout2, new LinearLayout.LayoutParams(b(240), -2));
        final int i2 = 0;
        textViewC.setOnClickListener(new View.OnClickListener(this) { // from class: y5
            public final /* synthetic */ C9426z5 P;

            {
                this.P = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i2) {
                    case 0:
                        InterfaceC0139Bi0 interfaceC0139Bi0 = this.P.O;
                        if (interfaceC0139Bi0 != null) {
                            interfaceC0139Bi0.k(Boolean.TRUE);
                        }
                        break;
                    default:
                        InterfaceC0139Bi0 interfaceC0139Bi1 = this.P.O;
                        if (interfaceC0139Bi1 != null) {
                            interfaceC0139Bi1.k(Boolean.FALSE);
                        }
                        break;
                }
            }
        });
        final int i3 = 1;
        textViewC2.setOnClickListener(new View.OnClickListener(this) { // from class: y5
            public final /* synthetic */ C9426z5 P;

            {
                this.P = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i3) {
                    case 0:
                        InterfaceC0139Bi0 interfaceC0139Bi0 = this.P.O;
                        if (interfaceC0139Bi0 != null) {
                            interfaceC0139Bi0.k(Boolean.TRUE);
                        }
                        break;
                    default:
                        InterfaceC0139Bi0 interfaceC0139Bi1 = this.P.O;
                        if (interfaceC0139Bi1 != null) {
                            interfaceC0139Bi1.k(Boolean.FALSE);
                        }
                        break;
                }
            }
        });
        frameLayout.setVisibility(this.R ? 0 : 8);
        linearLayout2.setVisibility(this.R ? 8 : 0);
        this.j0 = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    private final void setCollapsed(boolean z) {
        if (this.R == z) {
            return;
        }
        this.R = z;
        this.W.setVisibility(z ? 0 : 8);
        this.i0.setVisibility(this.R ? 8 : 0);
        InterfaceC0035Ai0 interfaceC0035Ai0 = this.Q;
        if (interfaceC0035Ai0 != null) {
            interfaceC0035Ai0.a();
        }
    }

    public final void a(C3004b6 c3004b6) {
        int i;
        Object next;
        Object next2;
        Object next3;
        String str;
        C5 c5A;
        List list = c3004b6.b;
        EnumC2025Tm enumC2025Tm = null;
        if ((list instanceof Collection) && list.isEmpty()) {
            i = 0;
        } else {
            Iterator it = list.iterator();
            i = 0;
            while (it.hasNext()) {
                if (((E5) it.next()).c == 3 && (i = i + 1) < 0) {
                    AbstractC6820pM.p();
                    throw null;
                }
            }
        }
        Iterator it2 = list.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (((E5) next).c != 2);
        E5 e5 = (E5) next;
        Iterator it3 = list.iterator();
        do {
            if (!it3.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it3.next();
        } while (((E5) next2).c != 4);
        E5 e6 = (E5) next2;
        Iterator it4 = list.iterator();
        do {
            if (!it4.hasNext()) {
                next3 = null;
                break;
            }
            next3 = it4.next();
        } while (((E5) next3).c != 1);
        E5 e7 = (E5) next3;
        int i2 = c3004b6.c;
        String str2 = c3004b6.f;
        boolean z = i2 == 3 && str2 != null;
        this.S = z;
        if (z && this.R) {
            setCollapsed(false);
        }
        C9126xy1 c9126xy1 = AbstractC7282r5.a;
        EnumC2025Tm enumC2025TmA = AbstractC7282r5.a(getContext());
        String str3 = (String) AbstractC6552oM.S((List) MayaForegroundService.W6.O.getValue());
        if (str3 != null && (c5A = D5.a(str3)) != null) {
            enumC2025Tm = c5A.O;
        }
        if (enumC2025TmA == null) {
            enumC2025TmA = enumC2025Tm == null ? EnumC2025Tm.a0 : enumC2025Tm;
        }
        int iG = W83.g(enumC2025TmA);
        this.U.setImageResource(iG);
        this.a0.setImageResource(iG);
        TextView textView = this.V;
        if (this.S) {
            str = "!";
        } else if (e6 != null) {
            str = "✕";
        } else if (true ^ list.isEmpty()) {
            str = i + "/" + list.size();
        } else {
            str = "";
        }
        textView.setText(str);
        CharSequence text = textView.getText();
        textView.setVisibility((text == null || text.length() == 0) ? 8 : 0);
        TextView textView2 = this.d0;
        String strH = c3004b6.a;
        if (AbstractC8011tn2.o(strH)) {
            strH = AbstractC8765wc3.h(getContext(), R.string.shell_overlay_task, new Object[0]);
        }
        textView2.setText(strH);
        TextView textView3 = this.e0;
        C3348cO0 c3348cO0 = new C3348cO0();
        if (i > 0) {
            c3348cO0.add(AbstractC8765wc3.h(getContext(), R.string.shell_overlay_steps_done, i + "/" + list.size()));
        }
        if (e5 != null) {
            c3348cO0.add("⏳ " + e5.a + ". " + AbstractC5868ln2.p0(60, e5.b));
        }
        if (e6 != null) {
            c3348cO0.add("❌ " + e6.a + ". " + AbstractC5868ln2.p0(60, e6.b));
        }
        if (e7 != null) {
            c3348cO0.add("◻️ " + e7.a + ". " + AbstractC5868ln2.p0(60, e7.b));
        }
        textView3.setText(AbstractC6552oM.Q(AbstractC6820pM.c(c3348cO0), "\n", null, null, null, 62));
        textView3.setVisibility(list.isEmpty() ? 8 : 0);
        TextView textView4 = this.f0;
        String str4 = c3004b6.d;
        textView4.setText(str4);
        textView4.setVisibility(AbstractC8011tn2.o(str4) ? 8 : 0);
        TextView textView5 = this.g0;
        if (str2 == null) {
            str2 = "";
        }
        textView5.setText(str2);
        textView5.setVisibility(this.S ? 0 : 8);
        this.h0.setVisibility(this.S ? 0 : 8);
    }

    public final int b(int i) {
        return (int) (i * this.T);
    }

    public final TextView c(int i, String str) {
        TextView textView = new TextView(getContext());
        textView.setText(str);
        textView.setTextColor(-1);
        textView.setTextSize(13.0f);
        textView.setGravity(17);
        textView.setPadding(b(10), b(9), b(10), b(9));
        textView.setClickable(true);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(b(12));
        gradientDrawable.setColor(i);
        textView.setBackground(gradientDrawable);
        return textView;
    }

    public final boolean getCollapsed() {
        return this.R;
    }

    public final InterfaceC0139Bi0 getOnConfirm() {
        return this.O;
    }

    public final InterfaceC0035Ai0 getOnModeChanged() {
        return this.Q;
    }

    public final InterfaceC0555Fi0 getOnMove() {
        return this.P;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b0.start();
        this.c0.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.b0.cancel();
        this.c0.cancel();
        super.onDetachedFromWindow();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.k0 = motionEvent.getRawX();
            this.l0 = motionEvent.getRawY();
            this.m0 = motionEvent.getRawX();
            this.n0 = motionEvent.getRawY();
            this.o0 = false;
        } else if (actionMasked == 2 && !this.o0) {
            float fAbs = Math.abs(motionEvent.getRawX() - this.k0);
            int i = this.j0;
            if (fAbs > i || Math.abs(motionEvent.getRawY() - this.l0) > i) {
                this.o0 = true;
            }
        }
        return this.o0;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.k0 = motionEvent.getRawX();
            this.l0 = motionEvent.getRawY();
            this.m0 = motionEvent.getRawX();
            this.n0 = motionEvent.getRawY();
            this.o0 = false;
        } else if (actionMasked == 1) {
            if (!this.o0 && (!this.S || this.R)) {
                setCollapsed(!this.R);
            }
            this.o0 = false;
        } else if (actionMasked == 2) {
            if (!this.o0) {
                float fAbs = Math.abs(motionEvent.getRawX() - this.k0);
                int i = this.j0;
                if (fAbs > i || Math.abs(motionEvent.getRawY() - this.l0) > i) {
                    this.o0 = true;
                }
            }
            if (this.o0) {
                InterfaceC0555Fi0 interfaceC0555Fi0 = this.P;
                if (interfaceC0555Fi0 != null) {
                    interfaceC0555Fi0.j(Integer.valueOf((int) (motionEvent.getRawX() - this.m0)), Integer.valueOf((int) (motionEvent.getRawY() - this.n0)));
                }
                this.m0 = motionEvent.getRawX();
                this.n0 = motionEvent.getRawY();
            }
        } else if (actionMasked == 3) {
            this.o0 = false;
        }
        return true;
    }

    public final void setOnConfirm(InterfaceC0139Bi0 interfaceC0139Bi0) {
        this.O = interfaceC0139Bi0;
    }

    public final void setOnModeChanged(InterfaceC0035Ai0 interfaceC0035Ai0) {
        this.Q = interfaceC0035Ai0;
    }

    public final void setOnMove(InterfaceC0555Fi0 interfaceC0555Fi0) {
        this.P = interfaceC0555Fi0;
    }
}
