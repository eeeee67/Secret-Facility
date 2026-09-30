/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Supplier
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Multimaps
 *  com.google.common.io.Closeables
 *  com.google.gson.GsonBuilder
 */
package snownee.kiwi.build;

import com.google.common.base.Supplier;
import com.google.common.collect.Maps;
import com.google.common.collect.Multimaps;
import com.google.common.io.Closeables;
import com.google.gson.GsonBuilder;
import java.io.Closeable;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.invoke.LambdaMetafactory;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.annotation.processing.AbstractProcessor;
import javax.annotation.processing.Filer;
import javax.annotation.processing.Messager;
import javax.annotation.processing.ProcessingEnvironment;
import javax.annotation.processing.RoundEnvironment;
import javax.annotation.processing.SupportedAnnotationTypes;
import javax.lang.model.SourceVersion;
import javax.lang.model.element.AnnotationMirror;
import javax.lang.model.element.AnnotationValue;
import javax.lang.model.element.Element;
import javax.lang.model.element.ElementKind;
import javax.lang.model.element.ExecutableElement;
import javax.lang.model.element.TypeElement;
import javax.lang.model.element.VariableElement;
import javax.lang.model.util.Elements;
import javax.tools.Diagnostic;
import javax.tools.StandardLocation;
import snownee.kiwi.KiwiAnnotationData;

@SupportedAnnotationTypes(value={"snownee.kiwi.KiwiModule", "snownee.kiwi.KiwiModule.Optional", "snownee.kiwi.KiwiModule.LoadingCondition", "snownee.kiwi.config.KiwiConfig", "snownee.kiwi.network.KiwiPacket", "net.minecraftforge.fml.common.Mod"})
public class KiwiAnnotationProcessor
extends AbstractProcessor {
    Messager messager;
    Filer filer;
    String modId;
    Elements elementUtils;
    TypeElement skipType;

    @Override
    public synchronized void init(ProcessingEnvironment processingEnv) {
        super.init(processingEnv);
        this.messager = processingEnv.getMessager();
        this.filer = processingEnv.getFiler();
        this.elementUtils = processingEnv.getElementUtils();
        this.skipType = processingEnv.getElementUtils().getTypeElement("snownee.kiwi.KiwiModule.Skip");
        Objects.requireNonNull(this.skipType);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Could not resolve type clashes
     * Unable to fully structure code
     */
    @Override
    public boolean process(Set<? extends TypeElement> annotations, RoundEnvironment roundEnv) {
        block23: {
            if (annotations.isEmpty()) {
                return true;
            }
            this.messager.printMessage(Diagnostic.Kind.NOTE, "KiwiAnnotationProcessor is processing");
            map = Multimaps.newMultimap((Map)Maps.newTreeMap(), (Supplier)(Supplier)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, newArrayList(), ()Ljava/util/Collection;)());
            for (TypeElement annotation : annotations) {
                className = annotation.getQualifiedName().toString();
                elementKind = ElementKind.CLASS;
                if ("snownee.kiwi.KiwiModule.Optional".equals(className)) {
                    className = "snownee.kiwi.KiwiModule$Optional";
                } else if ("snownee.kiwi.KiwiModule.LoadingCondition".equals(className)) {
                    className = "snownee.kiwi.KiwiModule$LoadingCondition";
                    elementKind = ElementKind.METHOD;
                }
                elements = roundEnv.getElementsAnnotatedWith(annotation);
                for (Element ele : elements) {
                    if (ele.getKind() != elementKind) {
                        this.messager.printMessage(Diagnostic.Kind.ERROR, "Annotated element is not matched", ele);
                        continue;
                    }
                    a = this.getAnnotation(ele, annotation);
                    if (a == null) continue;
                    o = Maps.newHashMap();
                    for (Map.Entry<? extends ExecutableElement, ? extends AnnotationValue> e : a.getElementValues().entrySet()) {
                        o.put(e.getKey().getSimpleName().toString(), KiwiAnnotationProcessor.mapValue(e.getValue()));
                    }
                    if ("net.minecraftforge.fml.common.Mod".equals(className)) {
                        if (this.modId == null) {
                            this.modId = (String)o.get("value");
                            continue;
                        }
                        this.messager.printMessage(Diagnostic.Kind.ERROR, "Found more than one @Mod");
                        continue;
                    }
                    if (elementKind == ElementKind.METHOD) {
                        target = ele.getEnclosingElement().toString();
                        o.put("method", ele.getSimpleName().toString());
                    } else {
                        target = ele.toString();
                    }
                    if (target.startsWith("snownee.kiwi.test.")) continue;
                    map.put((Object)annotation.getSimpleName().toString(), (Object)new KiwiAnnotationData(target, o.isEmpty() != false ? null : o));
                }
            }
            json = new GsonBuilder().setPrettyPrinting().create().toJson((Object)map.asMap());
            writer = null;
            try {
                file = this.filer.createResource(StandardLocation.CLASS_OUTPUT, "", this.modId + ".kiwi.json", new Element[0]);
                writer = new PrintWriter(file.openWriter());
                writer.write(json);
                ** try [egrp 1[TRYBLOCK] [0 : 543->552)] { 
            }
            catch (IOException e) {
                this.messager.printMessage(Diagnostic.Kind.ERROR, e.toString());
                break block23;
            }
            finally {
                try {
                    Closeables.close(writer, (boolean)true);
                }
                catch (IOException var6_9) {}
            }
lbl-1000:
            // 1 sources

            {
                Closeables.close((Closeable)writer, (boolean)true);
            }
lbl52:
            // 1 sources

            catch (IOException file) {}
            {
            }
        }
        return true;
    }

    @Override
    public SourceVersion getSupportedSourceVersion() {
        return SourceVersion.latestSupported();
    }

    private AnnotationMirror getAnnotation(Element elem, TypeElement annotation2) {
        if (elem == null) {
            return null;
        }
        List<? extends AnnotationMirror> annotations = elem.getAnnotationMirrors();
        if (annotations == null) {
            return null;
        }
        AnnotationMirror found = null;
        for (AnnotationMirror annotationMirror : annotations) {
            Element element = annotationMirror.getAnnotationType().asElement();
            if (!(element instanceof TypeElement)) continue;
            TypeElement annotationElement = (TypeElement)element;
            if (annotationElement.equals(this.skipType)) {
                return null;
            }
            if (!annotationElement.equals(annotation2)) continue;
            found = annotationMirror;
        }
        return found;
    }

    private static Object mapValue(AnnotationValue av) {
        List<Object> v = av.getValue();
        if (v instanceof VariableElement) {
            v = v.toString();
        } else if (v instanceof List) {
            v = ((List)v).stream().map(KiwiAnnotationProcessor::mapValue).toList();
        }
        return v;
    }
}

