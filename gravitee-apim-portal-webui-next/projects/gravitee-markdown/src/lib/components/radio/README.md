# Radio Component

Radio group input with label, options, validation, and error display. It is designed for GMD forms and can emit field state when `fieldKey` is provided.

## Usage

### Basic

```html
<gmd-radio name="plan" label="Plan" options="Basic,Pro,Enterprise"></gmd-radio>
```

### Required

```html
<gmd-radio name="plan" label="Plan" required="true" options="Basic,Pro,Enterprise"></gmd-radio>
```

### Field key for form state

```html
<gmd-radio name="plan" label="Plan" fieldKey="plan" required="true" options="Basic,Pro,Enterprise"></gmd-radio>
```

## Properties

| Property | Type | Default | Description |
| --- | --- | --- | --- |
| `fieldKey` | `string \| undefined` | `undefined` | Key used to emit form state events. |
| `name` | `string` | `''` | Radio name and id. |
| `label` | `string \| undefined` | `undefined` | Label shown above the group. |
| `value` | `string \| undefined` | `undefined` | Initial value. |
| `required` | `boolean` | `false` | Marks the field as required. |
| `options` | `string` | `''` | Comma-separated values or JSON array string. |
| `disabled` | `boolean` | `false` | Disables the group. |

## Options format

- Comma-separated: `"Basic,Pro,Enterprise"`
- JSON array: `'["Basic","Pro","Enterprise"]'`

## Theming tokens

| Token | CSS Variable | Default |
| --- | --- | --- |
| `label-text-size` | `--gmd-radio-label-text-size` | `0.875rem` |
| `label-text-weight` | `--gmd-radio-label-text-weight` | `500` |
| `label-text-color` | `--gmd-radio-label-text-color` | `inherit` |
| `option-text-size` | `--gmd-radio-option-text-size` | `0.875rem` |
| `option-text-color` | `--gmd-radio-option-text-color` | `inherit` |
| `required-text-color` | `--gmd-radio-required-text-color` | `var(--gmd-error, #d32f2f)` |
| `error-text-color` | `--gmd-radio-error-text-color` | `var(--gmd-error, #d32f2f)` |
| `error-text-size` | `--gmd-radio-error-text-size` | `0.8125rem` |

### SCSS override example

```scss
@use '@gravitee/gravitee-markdown' as gmd;

.my-scope {
  @include gmd.radio-overrides((
    label-text-color: #111827,
    option-text-color: #111827,
    error-text-color: #dc2626,
  ));
}
```
