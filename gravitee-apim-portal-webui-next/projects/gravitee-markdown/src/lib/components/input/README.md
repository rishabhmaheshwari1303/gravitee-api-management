# Input Component

Single-line text input with label, validation, and error display. It is designed for GMD forms and can emit field state when `fieldKey` is provided.

## Usage

### Basic

```html
<gmd-input name="email" label="Email" placeholder="you@example.com"></gmd-input>
```

### Required with validation

```html
<gmd-input name="company" label="Company" required="true" minLength="2" maxLength="50"></gmd-input>
```

### Field key for form state

```html
<gmd-input name="email" label="Email" fieldKey="email" required="true"></gmd-input>
```

## Properties

| Property | Type | Default | Description |
| --- | --- | --- | --- |
| `fieldKey` | `string \| undefined` | `undefined` | Key used to emit form state events. |
| `name` | `string` | `''` | Input name and id. |
| `label` | `string \| undefined` | `undefined` | Label shown above the input. |
| `placeholder` | `string \| undefined` | `undefined` | Placeholder text. |
| `value` | `string \| undefined` | `undefined` | Initial value. |
| `required` | `boolean` | `false` | Marks the field as required. |
| `minLength` | `number \| string \| undefined` | `undefined` | Minimum length constraint. |
| `maxLength` | `number \| string \| undefined` | `undefined` | Maximum length constraint. |
| `pattern` | `string \| undefined` | `undefined` | RegExp pattern constraint. |

## Theming tokens

| Token | CSS Variable | Default |
| --- | --- | --- |
| `label-text-size` | `--gmd-input-label-text-size` | `0.875rem` |
| `label-text-weight` | `--gmd-input-label-text-weight` | `500` |
| `label-text-color` | `--gmd-input-label-text-color` | `inherit` |
| `required-text-color` | `--gmd-input-required-text-color` | `var(--gmd-error, #d32f2f)` |
| `field-text-size` | `--gmd-input-field-text-size` | `1rem` |
| `field-text-color` | `--gmd-input-field-text-color` | `inherit` |
| `field-border-width` | `--gmd-input-field-border-width` | `1px` |
| `field-border-color` | `--gmd-input-field-border-color` | `var(--gmd-border, <theme outline>)` |
| `field-border-radius` | `--gmd-input-field-border-radius` | `<theme container-shape>` |
| `field-background-color` | `--gmd-input-field-background-color` | `#ffffff` |
| `field-focus-border-color` | `--gmd-input-field-focus-border-color` | `var(--gmd-primary, <theme primary>)` |
| `error-text-color` | `--gmd-input-error-text-color` | `var(--gmd-error, #d32f2f)` |
| `error-text-size` | `--gmd-input-error-text-size` | `0.8125rem` |

### SCSS override example

```scss
@use '@gravitee/gravitee-markdown' as gmd;

.my-scope {
  @include gmd.input-overrides((
    field-border-color: #94a3b8,
    field-focus-border-color: #2563eb,
    error-text-color: #dc2626,
  ));
}
```
