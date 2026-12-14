package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: ya3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9291ya3 {
    public static final C0950Jd a(C6775pA2 c6775pA2) {
        C0950Jd c0950Jd = c6775pA2.a;
        c0950Jd.getClass();
        long j = c6775pA2.b;
        return c0950Jd.subSequence(SA2.e(j), SA2.d(j));
    }

    public static final C0950Jd b(C6775pA2 c6775pA2, int i) {
        C0950Jd c0950Jd = c6775pA2.a;
        long j = c6775pA2.b;
        return c0950Jd.subSequence(SA2.d(j), Math.min(SA2.d(j) + i, c6775pA2.a.O.length()));
    }

    public static final C0950Jd c(C6775pA2 c6775pA2, int i) {
        C0950Jd c0950Jd = c6775pA2.a;
        long j = c6775pA2.b;
        return c0950Jd.subSequence(Math.max(0, SA2.e(j) - i), SA2.e(j));
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:103:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:108:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:111:0x0336  */
    /* JADX WARN: Code duplicated, block: B:112:0x0339  */
    /* JADX WARN: Code duplicated, block: B:114:0x0355  */
    /* JADX WARN: Code duplicated, block: B:117:0x0363  */
    /* JADX WARN: Code duplicated, block: B:119:0x0378  */
    /* JADX WARN: Code duplicated, block: B:121:0x0386  */
    /* JADX WARN: Code duplicated, block: B:123:0x038a  */
    /* JADX WARN: Code duplicated, block: B:126:0x039a  */
    /* JADX WARN: Code duplicated, block: B:127:0x039f  */
    /* JADX WARN: Code duplicated, block: B:130:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:131:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:134:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:136:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:139:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:140:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:141:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:144:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:145:0x0401  */
    /* JADX WARN: Code duplicated, block: B:148:0x0411  */
    /* JADX WARN: Code duplicated, block: B:150:0x0414  */
    /* JADX WARN: Code duplicated, block: B:151:0x0417  */
    /* JADX WARN: Code duplicated, block: B:152:0x041a  */
    /* JADX WARN: Code duplicated, block: B:155:0x0465  */
    /* JADX WARN: Code duplicated, block: B:156:0x046a  */
    /* JADX WARN: Code duplicated, block: B:160:0x0482  */
    /* JADX WARN: Code duplicated, block: B:162:0x0486 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:163:0x0488  */
    /* JADX WARN: Code duplicated, block: B:164:0x0490  */
    /* JADX WARN: Code duplicated, block: B:169:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:171:0x04ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:172:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:173:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:176:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:177:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:182:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:185:0x0502  */
    /* JADX WARN: Code duplicated, block: B:187:0x051d  */
    /* JADX WARN: Code duplicated, block: B:189:0x0521  */
    /* JADX WARN: Code duplicated, block: B:192:0x0531  */
    /* JADX WARN: Code duplicated, block: B:193:0x0536  */
    /* JADX WARN: Code duplicated, block: B:230:0x01df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:231:0x04e7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x018f  */
    /* JADX WARN: Code duplicated, block: B:65:0x0192  */
    /* JADX WARN: Code duplicated, block: B:67:0x0195 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x0197  */
    /* JADX WARN: Code duplicated, block: B:69:0x019a  */
    /* JADX WARN: Code duplicated, block: B:70:0x019d  */
    /* JADX WARN: Code duplicated, block: B:71:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:72:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:73:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:74:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:78:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:80:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:83:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:86:0x01f4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:89:0x0206  */
    /* JADX WARN: Code duplicated, block: B:91:0x0210  */
    /* JADX WARN: Code duplicated, block: B:93:0x0215 A[LOOP:2: B:92:0x0213->B:93:0x0215, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:96:0x0295  */
    /* JADX WARN: Code duplicated, block: B:97:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:99:0x02b3  */
    public static final AbstractC5375jy1 d(int i, C7639sQ c7639sQ) {
        TypedValue typedValue;
        long jB;
        long j;
        int i2;
        int i3;
        C6450nz0 c6450nz0;
        int i4;
        int i5;
        XmlPullParser xmlPullParser;
        int eventType;
        XmlResourceParser xmlResourceParser;
        C6450nz0 c6450nz1;
        Resources.Theme theme;
        int i6;
        C7789sz0 c7789sz0;
        C7521rz0 c7521rz0;
        String name;
        C6450nz0 c6450nz2;
        Resources.Theme theme2;
        int iHashCode;
        Q50 q50;
        AW2 aw2;
        char c;
        String string;
        String str;
        String string2;
        List list;
        int i7;
        TypedArray typedArrayL;
        String string3;
        String str2;
        String string4;
        List list2;
        C5062in c5062inI;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        C5062in c5062inI2;
        int i13;
        Shader shader;
        AbstractC8032tt c0453Ei2;
        Shader shader2;
        AbstractC8032tt c0453Ei3;
        int i14;
        String string5;
        String str3;
        int i15;
        int i16;
        int i17;
        ColorStateList colorStateListA;
        int i18 = 1;
        Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
        c7639sQ.l(AndroidCompositionLocals_androidKt.a);
        Resources resources = context.getResources();
        C6854pU1 c6854pU1 = (C6854pU1) c7639sQ.l(AndroidCompositionLocals_androidKt.d);
        synchronized (c6854pU1) {
            typedValue = (TypedValue) c6854pU1.a.f(i);
            if (typedValue == null) {
                typedValue = new TypedValue();
                resources.getValue(i, typedValue, true);
                C1495Oj1 c1495Oj1 = c6854pU1.a;
                int iD = c1495Oj1.d(i);
                Object[] objArr = c1495Oj1.c;
                Object obj = objArr[iD];
                c1495Oj1.b[iD] = i;
                objArr[iD] = typedValue;
            }
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence == null || !AbstractC5868ln2.D(charSequence, ".xml")) {
            c7639sQ.b0(-802884675);
            boolean zG = c7639sQ.g(context.getTheme()) | c7639sQ.g(charSequence) | c7639sQ.e(i);
            Object objQ = c7639sQ.Q();
            if (zG || objQ == C6300nQ.a) {
                try {
                    objQ = new C6613ob(((BitmapDrawable) resources.getDrawable(i, null)).getBitmap());
                    c7639sQ.l0(objQ);
                } catch (Exception e) {
                    throw new C6288nN("Error attempting to load resource: " + ((Object) charSequence), e);
                }
            }
            C6613ob c6613ob = (C6613ob) objQ;
            C1621Pp c1621Pp = new C1621Pp(c6613ob, 0L, Mf3.a(c6613ob.a.getWidth(), c6613ob.a.getHeight()));
            c7639sQ.r(false);
            return c1621Pp;
        }
        c7639sQ.b0(-803040357);
        Resources.Theme theme3 = context.getTheme();
        int i19 = typedValue.changingConfigurations;
        C7789sz0 c7789sz1 = (C7789sz0) c7639sQ.l(AndroidCompositionLocals_androidKt.c);
        C7521rz0 c7521rz1 = new C7521rz0(theme3, i);
        WeakReference weakReference = (WeakReference) c7789sz1.a.get(c7521rz1);
        C7254qz0 c7254qz0 = weakReference != null ? (C7254qz0) weakReference.get() : null;
        if (c7254qz0 == null) {
            XmlResourceParser xml = resources.getXml(i);
            int next = xml.next();
            while (next != 2 && next != 1) {
                next = xml.next();
            }
            if (next != 2) {
                throw new XmlPullParserException("No start tag found");
            }
            if (!AbstractC2894ag3.b(xml.getName(), "vector")) {
                throw new IllegalArgumentException("Only VectorDrawables and rasterized asset types are supported ex. PNG, JPG, WEBP");
            }
            AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
            C0530Fc c0530Fc = new C0530Fc(xml);
            TypedArray typedArrayL2 = AbstractC6622oc3.l(resources, theme3, attributeSetAsAttributeSet, WW.a);
            c0530Fc.b(typedArrayL2.getChangingConfigurations());
            boolean z = !AbstractC6622oc3.j(xml, "autoMirrored") ? false : typedArrayL2.getBoolean(5, false);
            c0530Fc.b(typedArrayL2.getChangingConfigurations());
            float fA = c0530Fc.a(typedArrayL2, "viewportWidth", 7, 0.0f);
            float fA2 = c0530Fc.a(typedArrayL2, "viewportHeight", 8, 0.0f);
            if (fA <= 0.0f) {
                throw new XmlPullParserException(typedArrayL2.getPositionDescription() + "<VectorGraphic> tag requires viewportWidth > 0");
            }
            if (fA2 <= 0.0f) {
                throw new XmlPullParserException(typedArrayL2.getPositionDescription() + "<VectorGraphic> tag requires viewportHeight > 0");
            }
            float dimension = typedArrayL2.getDimension(3, 0.0f);
            c0530Fc.b(typedArrayL2.getChangingConfigurations());
            float dimension2 = typedArrayL2.getDimension(2, 0.0f);
            c0530Fc.b(typedArrayL2.getChangingConfigurations());
            if (typedArrayL2.hasValue(1)) {
                TypedValue typedValue2 = new TypedValue();
                typedArrayL2.getValue(1, typedValue2);
                if (typedValue2.type == 2) {
                    j = C8427vM.h;
                } else {
                    if (AbstractC6622oc3.j(xml, "tint")) {
                        TypedValue typedValue3 = new TypedValue();
                        typedArrayL2.getValue(1, typedValue3);
                        int i20 = typedValue3.type;
                        if (i20 == 2) {
                            throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + typedValue3);
                        }
                        if (i20 < 28 || i20 > 31) {
                            Resources resources2 = typedArrayL2.getResources();
                            int resourceId = typedArrayL2.getResourceId(1, 0);
                            ThreadLocal threadLocal = HM.a;
                            try {
                                colorStateListA = HM.a(resources2, resources2.getXml(resourceId), theme3);
                            } catch (Exception unused) {
                                colorStateListA = null;
                            }
                        } else {
                            colorStateListA = ColorStateList.valueOf(typedValue3.data);
                        }
                    } else {
                        colorStateListA = null;
                    }
                    c0530Fc.b(typedArrayL2.getChangingConfigurations());
                    jB = colorStateListA != null ? Qh3.b(colorStateListA.getDefaultColor()) : C8427vM.h;
                }
                i2 = typedArrayL2.getInt(6, -1);
                c0530Fc.b(typedArrayL2.getChangingConfigurations());
                if (i2 == -1) {
                    i3 = 5;
                } else if (i2 != 3) {
                    i3 = 3;
                } else if (i2 == 5) {
                    i3 = 5;
                } else if (i2 != 9) {
                    switch (i2) {
                        case TYPE_ENUM_VALUE:
                            i3 = 13;
                            break;
                        case TYPE_SFIXED32_VALUE:
                            i3 = 14;
                            break;
                        case 16:
                            i3 = 12;
                            break;
                        default:
                            i3 = 5;
                            break;
                    }
                } else {
                    i3 = 9;
                }
                float f = dimension / resources.getDisplayMetrics().density;
                float f2 = dimension2 / resources.getDisplayMetrics().density;
                typedArrayL2.recycle();
                c6450nz0 = new C6450nz0(null, f, f2, fA, fA2, j, i3, z, 1);
                i4 = 0;
                while (xml.getEventType() != i18) {
                    if (xml.getDepth() < i18) {
                        i5 = 3;
                        if (xml.getEventType() == 3) {
                            C7789sz0 c7789sz2 = c7789sz1;
                            C7521rz0 c7521rz2 = c7521rz1;
                            c7254qz0 = new C7254qz0(c6450nz0.b(), i19);
                            c7789sz2.a.put(c7521rz2, new WeakReference(c7254qz0));
                        }
                    } else {
                        i5 = 3;
                    }
                    xmlPullParser = c0530Fc.a;
                    eventType = xmlPullParser.getEventType();
                    if (eventType != 2) {
                        xmlResourceParser = xml;
                        c6450nz1 = c6450nz0;
                        theme = theme3;
                        i6 = i19;
                        c7789sz0 = c7789sz1;
                        c7521rz0 = c7521rz1;
                        name = xmlPullParser.getName();
                        if (name != null) {
                            iHashCode = name.hashCode();
                            q50 = Q50.O;
                            aw2 = c0530Fc.c;
                            if (iHashCode != -1649314686) {
                                c6450nz2 = c6450nz1;
                                theme2 = theme;
                                c = '\t';
                                if (!name.equals("clip-path")) {
                                    TypedArray typedArrayL3 = AbstractC6622oc3.l(resources, theme2, attributeSetAsAttributeSet, WW.d);
                                    c0530Fc.b(typedArrayL3.getChangingConfigurations());
                                    string = typedArrayL3.getString(0);
                                    c0530Fc.b(typedArrayL3.getChangingConfigurations());
                                    if (string == null) {
                                        str = "";
                                    } else {
                                        str = string;
                                    }
                                    string2 = typedArrayL3.getString(1);
                                    c0530Fc.b(typedArrayL3.getChangingConfigurations());
                                    if (string2 == null) {
                                        int i21 = ZJ2.a;
                                        list = q50;
                                    } else {
                                        ArrayList arrayList = new ArrayList();
                                        aw2.q(string2, arrayList);
                                        list = arrayList;
                                    }
                                    typedArrayL3.recycle();
                                    c6450nz2.c();
                                    c6450nz2.i.add(new C6182mz0(str, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, list, 512));
                                    i7 = 1;
                                    i4++;
                                }
                            } else if (iHashCode != 3433509) {
                                c6450nz2 = c6450nz1;
                                theme2 = theme;
                                if (name.equals("path")) {
                                    typedArrayL = AbstractC6622oc3.l(resources, theme2, attributeSetAsAttributeSet, WW.c);
                                    c0530Fc.b(typedArrayL.getChangingConfigurations());
                                    if (AbstractC6622oc3.j(xmlPullParser, "pathData")) {
                                        throw new IllegalArgumentException("No path data available");
                                    }
                                    string3 = typedArrayL.getString(0);
                                    c0530Fc.b(typedArrayL.getChangingConfigurations());
                                    if (string3 == null) {
                                        str2 = "";
                                    } else {
                                        str2 = string3;
                                    }
                                    string4 = typedArrayL.getString(2);
                                    c0530Fc.b(typedArrayL.getChangingConfigurations());
                                    if (string4 == null) {
                                        int i22 = ZJ2.a;
                                        list2 = q50;
                                    } else {
                                        ArrayList arrayList2 = new ArrayList();
                                        aw2.q(string4, arrayList2);
                                        list2 = arrayList2;
                                    }
                                    c5062inI = AbstractC6622oc3.i(typedArrayL, c0530Fc.a, theme2, "fillColor", 1);
                                    c0530Fc.b(typedArrayL.getChangingConfigurations());
                                    float fA3 = c0530Fc.a(typedArrayL, "fillAlpha", 12, 1.0f);
                                    if (AbstractC6622oc3.j(c0530Fc.a, "strokeLineCap")) {
                                        i8 = typedArrayL.getInt(8, -1);
                                    } else {
                                        i8 = -1;
                                    }
                                    c0530Fc.b(typedArrayL.getChangingConfigurations());
                                    if (i8 != 0) {
                                        if (i8 != 1) {
                                            i9 = 2;
                                            if (i8 != 2) {
                                                i10 = 2;
                                            }
                                        } else {
                                            i9 = 2;
                                            i10 = 1;
                                        }
                                        if (AbstractC6622oc3.j(c0530Fc.a, "strokeLineJoin")) {
                                            c = '\t';
                                            i11 = typedArrayL.getInt(9, -1);
                                        } else {
                                            i11 = -1;
                                            c = '\t';
                                        }
                                        c0530Fc.b(typedArrayL.getChangingConfigurations());
                                        if (i11 != 0) {
                                            i12 = 0;
                                        } else if (i11 != 1) {
                                            i12 = i9;
                                        } else {
                                            i12 = 1;
                                        }
                                        float fA4 = c0530Fc.a(typedArrayL, "strokeMiterLimit", 10, 1.0f);
                                        c5062inI2 = AbstractC6622oc3.i(typedArrayL, c0530Fc.a, theme2, "strokeColor", 3);
                                        c0530Fc.b(typedArrayL.getChangingConfigurations());
                                        float fA5 = c0530Fc.a(typedArrayL, "strokeAlpha", 11, 1.0f);
                                        float fA6 = c0530Fc.a(typedArrayL, "strokeWidth", 4, 1.0f);
                                        float fA7 = c0530Fc.a(typedArrayL, "trimPathEnd", 6, 1.0f);
                                        float fA8 = c0530Fc.a(typedArrayL, "trimPathOffset", 7, 0.0f);
                                        float fA9 = c0530Fc.a(typedArrayL, "trimPathStart", 5, 0.0f);
                                        if (AbstractC6622oc3.j(c0530Fc.a, "fillType")) {
                                            i13 = typedArrayL.getInt(13, 0);
                                        } else {
                                            i13 = 0;
                                        }
                                        c0530Fc.b(typedArrayL.getChangingConfigurations());
                                        typedArrayL.recycle();
                                        shader = (Shader) c5062inI.b;
                                        if (shader == null && c5062inI.a == 0) {
                                            c0453Ei2 = null;
                                        } else if (shader != null) {
                                            c0453Ei2 = new C8300ut(shader);
                                        } else {
                                            c0453Ei2 = new C0453Ei2(Qh3.b(c5062inI.a));
                                        }
                                        shader2 = (Shader) c5062inI2.b;
                                        if (shader2 == null && c5062inI2.a == 0) {
                                            c0453Ei3 = null;
                                        } else if (shader2 != null) {
                                            c0453Ei3 = new C8300ut(shader2);
                                        } else {
                                            c0453Ei3 = new C0453Ei2(Qh3.b(c5062inI2.a));
                                        }
                                        if (i13 == 0) {
                                            i14 = 0;
                                        } else {
                                            i14 = 1;
                                        }
                                        c6450nz2.c();
                                        ((C6182mz0) AbstractC1329Mu.d(c6450nz2.i, 1)).j.add(new C3602dK2(str2, list2, i14, c0453Ei2, fA3, c0453Ei3, fA5, fA6, i10, i12, fA4, fA9, fA7, fA8));
                                    } else {
                                        i9 = 2;
                                    }
                                    i10 = 0;
                                    if (AbstractC6622oc3.j(c0530Fc.a, "strokeLineJoin")) {
                                        i11 = -1;
                                        c = '\t';
                                    } else {
                                        c = '\t';
                                        i11 = typedArrayL.getInt(9, -1);
                                    }
                                    c0530Fc.b(typedArrayL.getChangingConfigurations());
                                    if (i11 != 0) {
                                        i12 = 0;
                                    } else if (i11 != 1) {
                                        i12 = i9;
                                    } else {
                                        i12 = 1;
                                    }
                                    float fA10 = c0530Fc.a(typedArrayL, "strokeMiterLimit", 10, 1.0f);
                                    c5062inI2 = AbstractC6622oc3.i(typedArrayL, c0530Fc.a, theme2, "strokeColor", 3);
                                    c0530Fc.b(typedArrayL.getChangingConfigurations());
                                    float fA11 = c0530Fc.a(typedArrayL, "strokeAlpha", 11, 1.0f);
                                    float fA12 = c0530Fc.a(typedArrayL, "strokeWidth", 4, 1.0f);
                                    float fA13 = c0530Fc.a(typedArrayL, "trimPathEnd", 6, 1.0f);
                                    float fA14 = c0530Fc.a(typedArrayL, "trimPathOffset", 7, 0.0f);
                                    float fA15 = c0530Fc.a(typedArrayL, "trimPathStart", 5, 0.0f);
                                    if (AbstractC6622oc3.j(c0530Fc.a, "fillType")) {
                                        i13 = 0;
                                    } else {
                                        i13 = typedArrayL.getInt(13, 0);
                                    }
                                    c0530Fc.b(typedArrayL.getChangingConfigurations());
                                    typedArrayL.recycle();
                                    shader = (Shader) c5062inI.b;
                                    if (shader == null) {
                                        c0453Ei2 = null;
                                    } else if (shader != null) {
                                        c0453Ei2 = new C8300ut(shader);
                                    } else {
                                        c0453Ei2 = new C0453Ei2(Qh3.b(c5062inI.a));
                                    }
                                    shader2 = (Shader) c5062inI2.b;
                                    if (shader2 == null) {
                                        c0453Ei3 = null;
                                    } else if (shader2 != null) {
                                        c0453Ei3 = new C8300ut(shader2);
                                    } else {
                                        c0453Ei3 = new C0453Ei2(Qh3.b(c5062inI2.a));
                                    }
                                    if (i13 == 0) {
                                        i14 = 0;
                                    } else {
                                        i14 = 1;
                                    }
                                    c6450nz2.c();
                                    ((C6182mz0) AbstractC1329Mu.d(c6450nz2.i, 1)).j.add(new C3602dK2(str2, list2, i14, c0453Ei2, fA3, c0453Ei3, fA11, fA12, i10, i12, fA10, fA15, fA13, fA14));
                                }
                            } else if (iHashCode != 98629247 && name.equals("group")) {
                                theme2 = theme;
                                TypedArray typedArrayL4 = AbstractC6622oc3.l(resources, theme2, attributeSetAsAttributeSet, WW.b);
                                c0530Fc.b(typedArrayL4.getChangingConfigurations());
                                float fA16 = c0530Fc.a(typedArrayL4, "rotation", 5, 0.0f);
                                float f3 = typedArrayL4.getFloat(1, 0.0f);
                                c0530Fc.b(typedArrayL4.getChangingConfigurations());
                                float f4 = typedArrayL4.getFloat(2, 0.0f);
                                c0530Fc.b(typedArrayL4.getChangingConfigurations());
                                float fA17 = c0530Fc.a(typedArrayL4, "scaleX", 3, 1.0f);
                                float fA18 = c0530Fc.a(typedArrayL4, "scaleY", 4, 1.0f);
                                float fA19 = c0530Fc.a(typedArrayL4, "translateX", 6, 0.0f);
                                float fA20 = c0530Fc.a(typedArrayL4, "translateY", 7, 0.0f);
                                string5 = typedArrayL4.getString(0);
                                c0530Fc.b(typedArrayL4.getChangingConfigurations());
                                if (string5 == null) {
                                    str3 = "";
                                } else {
                                    str3 = string5;
                                }
                                typedArrayL4.recycle();
                                int i23 = ZJ2.a;
                                c6450nz1.c();
                                c6450nz2 = c6450nz1;
                                c6450nz2.i.add(new C6182mz0(str3, fA16, f3, f4, fA17, fA18, fA19, fA20, q50, 512));
                            } else {
                                c6450nz2 = c6450nz1;
                                theme2 = theme;
                            }
                            i7 = 1;
                        } else {
                            c6450nz2 = c6450nz1;
                            theme2 = theme;
                        }
                        xmlResourceParser.next();
                        i18 = i7;
                        theme3 = theme2;
                        c6450nz0 = c6450nz2;
                        c7521rz1 = c7521rz0;
                        c7789sz1 = c7789sz0;
                        i19 = i6;
                        xml = xmlResourceParser;
                    } else if (eventType != i5) {
                        xmlResourceParser = xml;
                        c6450nz2 = c6450nz0;
                        theme2 = theme3;
                        i6 = i19;
                        c7789sz0 = c7789sz1;
                        c7521rz0 = c7521rz1;
                    } else {
                        if ("group".equals(xmlPullParser.getName())) {
                            i15 = 1;
                            i16 = i4 + 1;
                            i17 = 0;
                            while (i17 < i16) {
                                c6450nz0.c();
                                ArrayList arrayList3 = c6450nz0.i;
                                C6182mz0 c6182mz0 = (C6182mz0) arrayList3.remove(arrayList3.size() - i15);
                                ((C6182mz0) AbstractC1329Mu.d(arrayList3, i15)).j.add(new YJ2(c6182mz0.a, c6182mz0.b, c6182mz0.c, c6182mz0.d, c6182mz0.e, c6182mz0.f, c6182mz0.g, c6182mz0.h, c6182mz0.i, c6182mz0.j));
                                i17++;
                                i15 = 1;
                                i16 = i16;
                                c7521rz1 = c7521rz1;
                                c7789sz1 = c7789sz1;
                                i19 = i19;
                                xml = xml;
                                c6450nz0 = c6450nz0;
                                theme3 = theme3;
                            }
                            xmlResourceParser = xml;
                            i6 = i19;
                            c7789sz0 = c7789sz1;
                            c7521rz0 = c7521rz1;
                            i7 = i15;
                            c6450nz2 = c6450nz0;
                            theme2 = theme3;
                            i4 = 0;
                        } else {
                            xmlResourceParser = xml;
                            i6 = i19;
                            c7789sz0 = c7789sz1;
                            c7521rz0 = c7521rz1;
                            c6450nz2 = c6450nz0;
                            theme2 = theme3;
                        }
                        c = '\t';
                        xmlResourceParser.next();
                        i18 = i7;
                        theme3 = theme2;
                        c6450nz0 = c6450nz2;
                        c7521rz1 = c7521rz0;
                        c7789sz1 = c7789sz0;
                        i19 = i6;
                        xml = xmlResourceParser;
                    }
                    i7 = 1;
                    c = '\t';
                    xmlResourceParser.next();
                    i18 = i7;
                    theme3 = theme2;
                    c6450nz0 = c6450nz2;
                    c7521rz1 = c7521rz0;
                    c7789sz1 = c7789sz0;
                    i19 = i6;
                    xml = xmlResourceParser;
                }
                C7789sz0 c7789sz3 = c7789sz1;
                C7521rz0 c7521rz3 = c7521rz1;
                c7254qz0 = new C7254qz0(c6450nz0.b(), i19);
                c7789sz3.a.put(c7521rz3, new WeakReference(c7254qz0));
            } else {
                jB = C8427vM.h;
            }
            j = jB;
            i2 = typedArrayL2.getInt(6, -1);
            c0530Fc.b(typedArrayL2.getChangingConfigurations());
            if (i2 == -1) {
                i3 = 5;
            } else if (i2 != 3) {
                i3 = 3;
            } else if (i2 == 5) {
                i3 = 5;
            } else if (i2 != 9) {
                switch (i2) {
                    case TYPE_ENUM_VALUE:
                        i3 = 13;
                        break;
                    case TYPE_SFIXED32_VALUE:
                        i3 = 14;
                        break;
                    case 16:
                        i3 = 12;
                        break;
                    default:
                        i3 = 5;
                        break;
                }
            } else {
                i3 = 9;
            }
            float f5 = dimension / resources.getDisplayMetrics().density;
            float f6 = dimension2 / resources.getDisplayMetrics().density;
            typedArrayL2.recycle();
            c6450nz0 = new C6450nz0(null, f5, f6, fA, fA2, j, i3, z, 1);
            i4 = 0;
            while (xml.getEventType() != i18) {
                if (xml.getDepth() < i18) {
                    i5 = 3;
                    if (xml.getEventType() == 3) {
                        C7789sz0 c7789sz4 = c7789sz1;
                        C7521rz0 c7521rz4 = c7521rz1;
                        c7254qz0 = new C7254qz0(c6450nz0.b(), i19);
                        c7789sz4.a.put(c7521rz4, new WeakReference(c7254qz0));
                    }
                } else {
                    i5 = 3;
                }
                xmlPullParser = c0530Fc.a;
                eventType = xmlPullParser.getEventType();
                if (eventType != 2) {
                    xmlResourceParser = xml;
                    c6450nz1 = c6450nz0;
                    theme = theme3;
                    i6 = i19;
                    c7789sz0 = c7789sz1;
                    c7521rz0 = c7521rz1;
                    name = xmlPullParser.getName();
                    if (name != null) {
                        iHashCode = name.hashCode();
                        q50 = Q50.O;
                        aw2 = c0530Fc.c;
                        if (iHashCode != -1649314686) {
                            c6450nz2 = c6450nz1;
                            theme2 = theme;
                            c = '\t';
                            if (!name.equals("clip-path")) {
                                TypedArray typedArrayL5 = AbstractC6622oc3.l(resources, theme2, attributeSetAsAttributeSet, WW.d);
                                c0530Fc.b(typedArrayL5.getChangingConfigurations());
                                string = typedArrayL5.getString(0);
                                c0530Fc.b(typedArrayL5.getChangingConfigurations());
                                if (string == null) {
                                    str = "";
                                } else {
                                    str = string;
                                }
                                string2 = typedArrayL5.getString(1);
                                c0530Fc.b(typedArrayL5.getChangingConfigurations());
                                if (string2 == null) {
                                    int i24 = ZJ2.a;
                                    list = q50;
                                } else {
                                    ArrayList arrayList4 = new ArrayList();
                                    aw2.q(string2, arrayList4);
                                    list = arrayList4;
                                }
                                typedArrayL5.recycle();
                                c6450nz2.c();
                                c6450nz2.i.add(new C6182mz0(str, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, list, 512));
                                i7 = 1;
                                i4++;
                            }
                        } else if (iHashCode != 3433509) {
                            c6450nz2 = c6450nz1;
                            theme2 = theme;
                            if (name.equals("path")) {
                                typedArrayL = AbstractC6622oc3.l(resources, theme2, attributeSetAsAttributeSet, WW.c);
                                c0530Fc.b(typedArrayL.getChangingConfigurations());
                                if (AbstractC6622oc3.j(xmlPullParser, "pathData")) {
                                    throw new IllegalArgumentException("No path data available");
                                }
                                string3 = typedArrayL.getString(0);
                                c0530Fc.b(typedArrayL.getChangingConfigurations());
                                if (string3 == null) {
                                    str2 = "";
                                } else {
                                    str2 = string3;
                                }
                                string4 = typedArrayL.getString(2);
                                c0530Fc.b(typedArrayL.getChangingConfigurations());
                                if (string4 == null) {
                                    int i25 = ZJ2.a;
                                    list2 = q50;
                                } else {
                                    ArrayList arrayList5 = new ArrayList();
                                    aw2.q(string4, arrayList5);
                                    list2 = arrayList5;
                                }
                                c5062inI = AbstractC6622oc3.i(typedArrayL, c0530Fc.a, theme2, "fillColor", 1);
                                c0530Fc.b(typedArrayL.getChangingConfigurations());
                                float fA21 = c0530Fc.a(typedArrayL, "fillAlpha", 12, 1.0f);
                                if (AbstractC6622oc3.j(c0530Fc.a, "strokeLineCap")) {
                                    i8 = -1;
                                } else {
                                    i8 = typedArrayL.getInt(8, -1);
                                }
                                c0530Fc.b(typedArrayL.getChangingConfigurations());
                                if (i8 != 0) {
                                    if (i8 != 1) {
                                        i9 = 2;
                                        if (i8 != 2) {
                                            i10 = 2;
                                        }
                                    } else {
                                        i9 = 2;
                                        i10 = 1;
                                    }
                                    if (AbstractC6622oc3.j(c0530Fc.a, "strokeLineJoin")) {
                                        i11 = -1;
                                        c = '\t';
                                    } else {
                                        c = '\t';
                                        i11 = typedArrayL.getInt(9, -1);
                                    }
                                    c0530Fc.b(typedArrayL.getChangingConfigurations());
                                    if (i11 != 0) {
                                        i12 = 0;
                                    } else if (i11 != 1) {
                                        i12 = i9;
                                    } else {
                                        i12 = 1;
                                    }
                                    float fA110 = c0530Fc.a(typedArrayL, "strokeMiterLimit", 10, 1.0f);
                                    c5062inI2 = AbstractC6622oc3.i(typedArrayL, c0530Fc.a, theme2, "strokeColor", 3);
                                    c0530Fc.b(typedArrayL.getChangingConfigurations());
                                    float fA111 = c0530Fc.a(typedArrayL, "strokeAlpha", 11, 1.0f);
                                    float fA112 = c0530Fc.a(typedArrayL, "strokeWidth", 4, 1.0f);
                                    float fA113 = c0530Fc.a(typedArrayL, "trimPathEnd", 6, 1.0f);
                                    float fA114 = c0530Fc.a(typedArrayL, "trimPathOffset", 7, 0.0f);
                                    float fA115 = c0530Fc.a(typedArrayL, "trimPathStart", 5, 0.0f);
                                    if (AbstractC6622oc3.j(c0530Fc.a, "fillType")) {
                                        i13 = 0;
                                    } else {
                                        i13 = typedArrayL.getInt(13, 0);
                                    }
                                    c0530Fc.b(typedArrayL.getChangingConfigurations());
                                    typedArrayL.recycle();
                                    shader = (Shader) c5062inI.b;
                                    if (shader == null) {
                                        c0453Ei2 = null;
                                    } else if (shader != null) {
                                        c0453Ei2 = new C8300ut(shader);
                                    } else {
                                        c0453Ei2 = new C0453Ei2(Qh3.b(c5062inI.a));
                                    }
                                    shader2 = (Shader) c5062inI2.b;
                                    if (shader2 == null) {
                                        c0453Ei3 = null;
                                    } else if (shader2 != null) {
                                        c0453Ei3 = new C8300ut(shader2);
                                    } else {
                                        c0453Ei3 = new C0453Ei2(Qh3.b(c5062inI2.a));
                                    }
                                    if (i13 == 0) {
                                        i14 = 0;
                                    } else {
                                        i14 = 1;
                                    }
                                    c6450nz2.c();
                                    ((C6182mz0) AbstractC1329Mu.d(c6450nz2.i, 1)).j.add(new C3602dK2(str2, list2, i14, c0453Ei2, fA21, c0453Ei3, fA111, fA112, i10, i12, fA110, fA115, fA113, fA114));
                                } else {
                                    i9 = 2;
                                }
                                i10 = 0;
                                if (AbstractC6622oc3.j(c0530Fc.a, "strokeLineJoin")) {
                                    i11 = -1;
                                    c = '\t';
                                } else {
                                    c = '\t';
                                    i11 = typedArrayL.getInt(9, -1);
                                }
                                c0530Fc.b(typedArrayL.getChangingConfigurations());
                                if (i11 != 0) {
                                    i12 = 0;
                                } else if (i11 != 1) {
                                    i12 = i9;
                                } else {
                                    i12 = 1;
                                }
                                float fA116 = c0530Fc.a(typedArrayL, "strokeMiterLimit", 10, 1.0f);
                                c5062inI2 = AbstractC6622oc3.i(typedArrayL, c0530Fc.a, theme2, "strokeColor", 3);
                                c0530Fc.b(typedArrayL.getChangingConfigurations());
                                float fA117 = c0530Fc.a(typedArrayL, "strokeAlpha", 11, 1.0f);
                                float fA118 = c0530Fc.a(typedArrayL, "strokeWidth", 4, 1.0f);
                                float fA119 = c0530Fc.a(typedArrayL, "trimPathEnd", 6, 1.0f);
                                float fA1110 = c0530Fc.a(typedArrayL, "trimPathOffset", 7, 0.0f);
                                float fA1111 = c0530Fc.a(typedArrayL, "trimPathStart", 5, 0.0f);
                                if (AbstractC6622oc3.j(c0530Fc.a, "fillType")) {
                                    i13 = 0;
                                } else {
                                    i13 = typedArrayL.getInt(13, 0);
                                }
                                c0530Fc.b(typedArrayL.getChangingConfigurations());
                                typedArrayL.recycle();
                                shader = (Shader) c5062inI.b;
                                if (shader == null) {
                                    c0453Ei2 = null;
                                } else if (shader != null) {
                                    c0453Ei2 = new C8300ut(shader);
                                } else {
                                    c0453Ei2 = new C0453Ei2(Qh3.b(c5062inI.a));
                                }
                                shader2 = (Shader) c5062inI2.b;
                                if (shader2 == null) {
                                    c0453Ei3 = null;
                                } else if (shader2 != null) {
                                    c0453Ei3 = new C8300ut(shader2);
                                } else {
                                    c0453Ei3 = new C0453Ei2(Qh3.b(c5062inI2.a));
                                }
                                if (i13 == 0) {
                                    i14 = 0;
                                } else {
                                    i14 = 1;
                                }
                                c6450nz2.c();
                                ((C6182mz0) AbstractC1329Mu.d(c6450nz2.i, 1)).j.add(new C3602dK2(str2, list2, i14, c0453Ei2, fA21, c0453Ei3, fA117, fA118, i10, i12, fA116, fA1111, fA119, fA1110));
                            }
                        } else if (iHashCode != 98629247) {
                            c6450nz2 = c6450nz1;
                            theme2 = theme;
                        } else {
                            theme2 = theme;
                            TypedArray typedArrayL6 = AbstractC6622oc3.l(resources, theme2, attributeSetAsAttributeSet, WW.b);
                            c0530Fc.b(typedArrayL6.getChangingConfigurations());
                            float fA120 = c0530Fc.a(typedArrayL6, "rotation", 5, 0.0f);
                            float f7 = typedArrayL6.getFloat(1, 0.0f);
                            c0530Fc.b(typedArrayL6.getChangingConfigurations());
                            float f8 = typedArrayL6.getFloat(2, 0.0f);
                            c0530Fc.b(typedArrayL6.getChangingConfigurations());
                            float fA121 = c0530Fc.a(typedArrayL6, "scaleX", 3, 1.0f);
                            float fA122 = c0530Fc.a(typedArrayL6, "scaleY", 4, 1.0f);
                            float fA123 = c0530Fc.a(typedArrayL6, "translateX", 6, 0.0f);
                            float fA22 = c0530Fc.a(typedArrayL6, "translateY", 7, 0.0f);
                            string5 = typedArrayL6.getString(0);
                            c0530Fc.b(typedArrayL6.getChangingConfigurations());
                            if (string5 == null) {
                                str3 = "";
                            } else {
                                str3 = string5;
                            }
                            typedArrayL6.recycle();
                            int i26 = ZJ2.a;
                            c6450nz1.c();
                            c6450nz2 = c6450nz1;
                            c6450nz2.i.add(new C6182mz0(str3, fA120, f7, f8, fA121, fA122, fA123, fA22, q50, 512));
                        }
                        i7 = 1;
                    } else {
                        c6450nz2 = c6450nz1;
                        theme2 = theme;
                    }
                    xmlResourceParser.next();
                    i18 = i7;
                    theme3 = theme2;
                    c6450nz0 = c6450nz2;
                    c7521rz1 = c7521rz0;
                    c7789sz1 = c7789sz0;
                    i19 = i6;
                    xml = xmlResourceParser;
                } else if (eventType != i5) {
                    xmlResourceParser = xml;
                    c6450nz2 = c6450nz0;
                    theme2 = theme3;
                    i6 = i19;
                    c7789sz0 = c7789sz1;
                    c7521rz0 = c7521rz1;
                } else {
                    if ("group".equals(xmlPullParser.getName())) {
                        i15 = 1;
                        i16 = i4 + 1;
                        i17 = 0;
                        while (i17 < i16) {
                            c6450nz0.c();
                            ArrayList arrayList6 = c6450nz0.i;
                            C6182mz0 c6182mz1 = (C6182mz0) arrayList6.remove(arrayList6.size() - i15);
                            ((C6182mz0) AbstractC1329Mu.d(arrayList6, i15)).j.add(new YJ2(c6182mz1.a, c6182mz1.b, c6182mz1.c, c6182mz1.d, c6182mz1.e, c6182mz1.f, c6182mz1.g, c6182mz1.h, c6182mz1.i, c6182mz1.j));
                            i17++;
                            i15 = 1;
                            i16 = i16;
                            c7521rz1 = c7521rz1;
                            c7789sz1 = c7789sz1;
                            i19 = i19;
                            xml = xml;
                            c6450nz0 = c6450nz0;
                            theme3 = theme3;
                        }
                        xmlResourceParser = xml;
                        i6 = i19;
                        c7789sz0 = c7789sz1;
                        c7521rz0 = c7521rz1;
                        i7 = i15;
                        c6450nz2 = c6450nz0;
                        theme2 = theme3;
                        i4 = 0;
                    } else {
                        xmlResourceParser = xml;
                        i6 = i19;
                        c7789sz0 = c7789sz1;
                        c7521rz0 = c7521rz1;
                        c6450nz2 = c6450nz0;
                        theme2 = theme3;
                    }
                    c = '\t';
                    xmlResourceParser.next();
                    i18 = i7;
                    theme3 = theme2;
                    c6450nz0 = c6450nz2;
                    c7521rz1 = c7521rz0;
                    c7789sz1 = c7789sz0;
                    i19 = i6;
                    xml = xmlResourceParser;
                }
                i7 = 1;
                c = '\t';
                xmlResourceParser.next();
                i18 = i7;
                theme3 = theme2;
                c6450nz0 = c6450nz2;
                c7521rz1 = c7521rz0;
                c7789sz1 = c7789sz0;
                i19 = i6;
                xml = xmlResourceParser;
            }
            C7789sz0 c7789sz5 = c7789sz1;
            C7521rz0 c7521rz5 = c7521rz1;
            c7254qz0 = new C7254qz0(c6450nz0.b(), i19);
            c7789sz5.a.put(c7521rz5, new WeakReference(c7254qz0));
        }
        C3334cK2 c3334cK2D = AbstractC3959ef3.d(c7254qz0.a, c7639sQ);
        c7639sQ.r(false);
        return c3334cK2D;
    }

    public static final void e(TextPaint textPaint, float f) {
        if (Float.isNaN(f)) {
            return;
        }
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        textPaint.setAlpha(Math.round(f * 255));
    }
}
