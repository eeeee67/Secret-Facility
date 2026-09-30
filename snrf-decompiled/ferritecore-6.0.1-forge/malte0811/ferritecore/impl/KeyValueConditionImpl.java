/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Splitter
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.StateDefinition
 *  net.minecraft.world.level.block.state.properties.Property
 *  org.apache.commons.lang3.tuple.Pair
 */
package malte0811.ferritecore.impl;

import com.google.common.base.Splitter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import malte0811.ferritecore.impl.Deduplicator;
import malte0811.ferritecore.util.PredicateHelper;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.Property;
import org.apache.commons.lang3.tuple.Pair;

public class KeyValueConditionImpl {
    private static final Map<Pair<Property<?>, Comparable<?>>, Predicate<BlockState>> STATE_HAS_PROPERTY_CACHE = new ConcurrentHashMap();

    public static Predicate<BlockState> getPredicate(StateDefinition<Block, BlockState> stateContainer, String key, String value, Splitter splitter) {
        Predicate<BlockState> isMatchedState;
        List matchedStates;
        boolean invert;
        Property property = stateContainer.m_61081_(key);
        if (property == null) {
            throw new RuntimeException(String.format("Unknown property '%s' on '%s'", key, ((Block)stateContainer.m_61091_()).toString()));
        }
        String valueNoInvert = value;
        boolean bl = invert = !valueNoInvert.isEmpty() && valueNoInvert.charAt(0) == '!';
        if (invert) {
            valueNoInvert = valueNoInvert.substring(1);
        }
        if ((matchedStates = splitter.splitToList((CharSequence)valueNoInvert)).isEmpty()) {
            throw new RuntimeException(String.format("Empty value '%s' for property '%s' on '%s'", value, key, ((Block)stateContainer.m_61091_()).toString()));
        }
        if (matchedStates.size() == 1) {
            isMatchedState = KeyValueConditionImpl.getBlockStatePredicate(stateContainer, property, valueNoInvert, key, value);
        } else {
            List subPredicates = matchedStates.stream().map(subValue -> KeyValueConditionImpl.getBlockStatePredicate(stateContainer, property, subValue, key, value)).collect(Collectors.toCollection(ArrayList::new));
            PredicateHelper.canonize(subPredicates);
            isMatchedState = Deduplicator.or(subPredicates);
        }
        return invert ? isMatchedState.negate() : isMatchedState;
    }

    private static <T extends Comparable<T>> Predicate<BlockState> getBlockStatePredicate(StateDefinition<Block, BlockState> container, Property<T> property, String subValue, String key, String value) {
        Optional optional = property.m_6215_(subValue);
        if (optional.isEmpty()) {
            throw new RuntimeException(String.format("Unknown value '%s' for property '%s' on '%s' in '%s'", subValue, key, ((Block)container.m_61091_()).toString(), value));
        }
        Comparable unwrapped = (Comparable)optional.get();
        return STATE_HAS_PROPERTY_CACHE.computeIfAbsent(Pair.of(property, (Object)unwrapped), pair -> {
            Comparable valueInt = (Comparable)pair.getRight();
            Property propInt = (Property)pair.getLeft();
            return state -> state.m_61143_(propInt).equals(valueInt);
        });
    }
}

